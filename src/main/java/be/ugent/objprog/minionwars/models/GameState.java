package be.ugent.objprog.minionwars.models;

import be.ugent.objprog.minionwars.game.*;
import be.ugent.objprog.minionwars.gui.models.MinionPickedListener;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableSet;

import java.util.ArrayList;
import java.util.List;

/**
 * Houdt alle modellen bij van de spelfase.
 * <ul>
 *     <li>Welke minions van de huidige speler actief zijn - zich nog kunnen verplaatsen en aanvallen</li>
 *     <li>Welke acties de huidige minion nog heeft (via een {@link ActionOptionsModel}) </li>
 * </ul>
 * Laat toe
 * om een {@link TurnListener} te registreren voor beurtwisselingen in deze fase.
 * <p>Zorgt voor een aantal aspecten van het spelverloop:
 * <ul>
 *     <li>Bij de start van elke beurt worden de effecten op de minions uitgevoerd</li>
 *     <li>Op het einde van de beurt wordt de duurtijd van de effecten verminderd</li>
 *     <li>Biedt ook methoden om verschillende acties uit te voeren binnen het spel: een minion
 *     verplaatsen, een minion aanvallen, een minion genezen, rusten, aanval weigeren, verplaatsing
 *     weigeren, een kracht uitvoeren op een minion, …</li>
 * </ul>
 */
public class GameState extends CommonState {

    private final World world;
    private final ObservableSet<Minion> activeMinions;
    private final List<MinionPickedListener> minionPickedListeners;
    private final ActionOptionsModel actionOptions;

    private Cell currentCell;

    public GameState(World world, Player[] players, GamePhaseModel gamePhaseModel) {
        super(players, gamePhaseModel);
        this.world = world;
        this.activeMinions = FXCollections.observableSet();
        this.currentCell = null;
        this.minionPickedListeners = new ArrayList<>();
        this.actionOptions = new ActionOptionsModel(this);

        activeMinions.addListener((Observable ignored) -> actionOptions.allowMoveAndAttack());
    }

    /* ACTIVE MINIONS
     * ========================== */

    public ObservableSet<Minion> getActiveMinions() {
        return activeMinions;
    }

    public int getActiveMinionCount() {
        return activeMinions.size();
    }

    public boolean isActiveMinion(Minion minion) {
        return minion != null && activeMinions.contains(minion);
    }

    public ActionOptionsModel actionOptions() {
        return actionOptions;
    }

    /* MINION PICKED
     * ============= */

    public Cell getCurrentCell() {
        return currentCell;
    }

    /**
     * Stelt in (vanuit de UI) op welke cel de minion zich bevindt
     * die nu aan de beurt is.
     */
    public void setCurrentCell(Cell cell) {
        if (cell != null) { // cell null
            Minion minion = cell.getMinion();
            if (minion != null) {
                this.currentCell = cell;
                fireMinionPicked(minion);
            }
        }
    }

    private void currentMinionStatusChanged() {
        fireMinionPicked(currentCell.getMinion());
    }

    private void fireMinionPicked(Minion minion) {
        for (MinionPickedListener listener : minionPickedListeners) {
            listener.minionPicked(minion);
        }
    }

    public void addMinionPickedListener(MinionPickedListener listener) {
        minionPickedListeners.add(listener);
    }

    /* BEGIN EN EINDE VAN DE FASE/BEURT
     * ================================ */

    @Override
    public void gamePhaseStarted() {
        currentPlayerIndex = 0;
        startTurn();
    }

    @Override
    public void placementPhaseStarted() {
        // deze klasse wordt niet gebruikt in de plaatsingsfase
    }

    /**
     * Stel de lijst op van actieve minions van de huidige speler en voer op elke minion
     * de betreffende effecten uit.
     */
    @Override
    protected void startTurn() {
        activeMinions.clear();
        Player player = getCurrentPlayer();
        for (Cell cell : world) {
            Minion minion = cell.getMinion();
            if (minion != null && minion.getOwner() == player) {
                minion.effects().execute();
                activeMinions.add(minion);
                // hack: toegevoegd zelfs als ze direct wordt verwijderd, om luisteraars
                // te activeren, zodat correcte aantal minions getoond wordt
                if (minion.isDead()) {
                    cell.removeMinion();
                    activeMinions.remove(minion);
                } else if (minion.isParalysed()) {
                    activeMinions.remove(minion);
                }
            }
        }

        // breng luisteraars op de hoogte dat een nieuwe beurt is begonnen
        super.startTurn();
    }

    /**
     * Reduceert de tijdsduur van de effecten op alle minions
     * van de huidige speler, op het einde van elke beurt.
     */
    private void endTurn() {
        Player player = getCurrentPlayer();
        for (Cell cell : world) {
            Minion minion = cell.getMinion();
            if (minion != null && minion.getOwner() == player) {
                minion.effects().reduce();
            }
        }
    }

    /**
     * Wisselt tussen beide spelers.
     */
    public void nextPlayer() {
        endTurn();
        currentPlayerIndex = 1 - currentPlayerIndex;
        startTurn();
    }

    /* ACTIES
     * ========================== */

    /**
     * Verplaatst de huidige minion naar de opgegeven plaats.
     */
    public void moveMinionTo(Cell destination) {
        if (currentCell != destination) { // wellicht niet nodig
            destination.addMinion(currentCell.getMinion());
            currentCell.removeMinion();
            setCurrentCell(destination); // de nieuwe cel kan al gebruikt worden als reactie op setHasMoved()!
            currentMinionStatusChanged(); // misschien kan hij niet meer aanvallen omdat hij nu op een berg staat
            actionOptions.setHasMoved();
        }
    }

    public void attackMinionAt(Cell enemyCell, boolean useSpecialAttack) {
        Minion enemy = enemyCell.getMinion();
        Minion friend = currentCell.getMinion();
        if (useSpecialAttack && !friend.needsRest()) {
            Effect effect = friend.getMinionType().effect();
            effect.attachToFriendly(friend);
            effect.attachToEnemy(enemy);
            friend.setNeedsRest();
        }
        enemy.attackedBy(friend);
        if (enemy.isDead()) {
            enemyCell.removeMinion();
        }
        currentMinionStatusChanged(); // misschien werd een effect toegevoegd aan de huidige minion
        actionOptions.setHasAttacked();
    }

    public void declineAttack() {
        actionOptions.setHasAttacked();
    }

    public void declineMove() {
        actionOptions.setHasMoved();
    }

    public void rest() {
        currentCell.getMinion().rest();
        actionOptions.setHasMovedAndAttacked();
    }

    public void heal() {
        currentCell.getMinion().heal();
        currentMinionStatusChanged();
        actionOptions.setHasAttacked();
    }

    public void applyPowerTo(Power power, Iterable<Cell> cells) {
        Player currentPlayer = getCurrentPlayer();
        for (Cell cell : cells) {
            Minion minion = cell.getMinion();
            if (minion != null) {
                power.apply(minion, currentPlayer);
                currentPlayer.getPowersUsed().add(power);
                if (minion.isDead()) {
                    cell.removeMinion();
                }
            }
        }
        // er is een kans dat de huidige minion genezen is
        currentMinionStatusChanged();
    }
}
