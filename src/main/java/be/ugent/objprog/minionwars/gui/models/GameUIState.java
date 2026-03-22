package be.ugent.objprog.minionwars.gui.models;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.game.Player;
import be.ugent.objprog.minionwars.game.Power;
import be.ugent.objprog.minionwars.gui.mouse.*;
import be.ugent.objprog.minionwars.models.GameState;
import be.ugent.objprog.minionwars.models.TurnListener;
import be.ugent.objprog.minionwars.start.GameOverPanel;
import javafx.application.Platform;
import javafx.beans.Observable;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableSet;

/**
 * Verzamelt modellen die gebruikt worden in de spelfase. Breidt de (bestaande) BoardUIState uit
 * met twee modellen:
 * <ul>
 *     <li>Welke kracht er op dit moment geselecteerd is (in het kracht-menu)</li>
 *     <li>Of de speciale aanval is aangevinkt (in de aanvalstab)</li>
 * </ul>
 * Biedt ook enkele methoden waarmee de mouse handlers acties kunnen uitvoeren (aanvallen, verplaatsen, kracht toepassen, …).
 * <p>Vertelt {@link GameState} welke minion door de gebruiker werd gekozen met de bedoeling die te verplaatsen of ermee aan te vallen. </p>
 */
public class GameUIState extends CommonUIState implements TurnListener {

    private final ObjectProperty<Power> selectedPower;
    private final BooleanProperty specialAttack;

    // mouse handlers voor deze fase
    private final MouseHandler selectionMouseHandler;
    private final MouseHandler attackMouseHandler;
    private final MouseHandler moveMouseHandler;
    private final MouseHandler nullMouseHandler;

    private final GameState gameState;

    public GameUIState(GameState gameState, BoardUIState boardUIState) {
        super(boardUIState);
        this.selectedPower = new SimpleObjectProperty<>(null);
        this.specialAttack = new SimpleBooleanProperty(false);
        this.gameState = gameState;

        selectionMouseHandler = new GameSelectionMouseHandler(this);
        attackMouseHandler = new AttackMouseHandler(this, gameState);
        moveMouseHandler = new MoveMinionMouseHandler(this);
        nullMouseHandler = new NullMouseHandler();

        // registreer diverse luisteraars
        gameState.addTurnListener(this);
        gameState.getActiveMinions().addListener((Observable ignored) -> getSelectedCells().clear());

        getSelectedCells().addListener((Observable ignored) -> this.gameState.setCurrentCell(getSelectedCell()));
    }

    /**
     * Kijkt bij het begin van elke beurt of de speler nog minions heeft.
     */
    @Override
    public void turnStarted(Player player, Player opponent) {
        if (player.getMinionCount() <= 0) {
            checkGameOver(player, opponent);
        }
    }

    public ObjectProperty<Power> selectedPowerProperty() {
        return selectedPower;
    }

    public Power getSelectedPower() {
        return selectedPower.get();
    }


    public BooleanProperty specialAttackProperty() {
        return specialAttack;
    }

    /**
     * Geeft de cel terug die momenteel geselecteerd is. Gebruikt in de spelfase wanneer er hoogstens één cel is geselecteerd.
     */
    public Cell getSelectedCell() {
        ObservableSet<Cell> selectedCells = getSelectedCells();
        return selectedCells.isEmpty() ? null : selectedCells.iterator().next();
    }

    /**
     * Selecteert de gegeven cel.
     */
    private void setSelectedCell(Cell cell) {
        ObservableSet<Cell> selectedCells = getSelectedCells();
        selectedCells.clear();
        selectedCells.add(cell);
    }

    /* MOUSE HANDLERS
       ==================== */

    public void setSelectMouseHandler() {
        setMouseHandler(selectionMouseHandler);
    }

    public void setAttackMouseHandler() {
        if (gameState.getCurrentCell().getType().allowsAttack()) {
            setMouseHandler(attackMouseHandler);
        } else {
            setMouseHandler(nullMouseHandler);
        }
    }

    public void setMoveMouseHandler() {
        setMouseHandler(moveMouseHandler);
    }

    public void setNullMouseHandler() {
        setMouseHandler(nullMouseHandler);
    }

    public void setPowerMouseHandler(int radius) {
        setMouseHandler(new PowerMouseHandler(radius, this)); // telkens opnieuw aanmaken, kost niet echt veel
    }

    /* ACTIES
     * ========================== */

    private void checkGameOver(Player player, Player opponent) {
        if (player.getMinionCount() <= 0) {
            // hack: runLater laat toe dat de menu-hoofding nog wordt aangepast vooraleer
            // de dialoog getoond wordt
            Platform.runLater(() ->
                    new GameOverPanel(opponent.getName()).showDialogAndWait()
            );
        }
    }

    public void moveCurrentMinionTo(Cell cell) {
        gameState.moveMinionTo(cell);
        setSelectedCell(cell);
        setHighlightedCell(null);
    }

    public void attackMinionAt(Cell cell) {
        gameState.attackMinionAt(cell, specialAttack.get());
        checkGameOver(gameState.getOtherPlayer(), gameState.getCurrentPlayer());
        setHighlightedCell(null);
    }

    public void applyPower() {
        Power power = selectedPower.get();
        if (power != null) {
            gameState.applyPowerTo(power, getCellsWithOverlay());
            checkGameOver(gameState.getOtherPlayer(), gameState.getCurrentPlayer());
            selectedPower.set(null);
        }
    }
}
