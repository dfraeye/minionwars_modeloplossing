package be.ugent.objprog.minionwars.models;

import javafx.beans.InvalidationListener;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * Houdt bij welke opties (aanvallen of verplaatsen) de huidige minion (nog) heeft voor deze beurt.
 */
public class ActionOptionsModel {

    private final ObjectProperty<Options> actionOptions;
    private final GameState gameState;

    public ActionOptionsModel(GameState gameState) {
        this.actionOptions = new SimpleObjectProperty<>(Options.ALL);
        this.gameState = gameState;
        // Dat GameState en ActionOptionsModel naar elkaar verwijzen is niet ideaal.
        // We gebruiken deze constructie hier enkel om niet alle functionaliteit in
        // één grote klasse te stoppen.
    }

    /**
     * Geeft aan welke opties de huidige minion nog heeft voor deze beurt.
     */
    private enum Options {
        ALL,    // Alle opties, er kan ook nog een andere minion geselecteerd worden
        MOVE,   // Enkel verplaatsen
        ATTACK, // Enkel aanvallen
        // NONE,   // Geen opties meer (wordt niet echt gebruikt
    }

    public void addListener(InvalidationListener listener) {
        actionOptions.addListener(listener);
    }

    public boolean moveDenied() {
        return actionOptions.get() == Options.ATTACK;
    }

    public boolean attackDenied() {
        return actionOptions.get() == Options.MOVE;
    }

    public boolean moveOrAttackDenied() {
        return actionOptions.get() != Options.ALL;
    }

    public void allowMoveAndAttack() {
        actionOptions.set(Options.ALL);
    }

    public void setHasMoved() {
        if (actionOptions.get() == Options.ALL) {
            actionOptions.set(Options.ATTACK);
        } else {
            deactivateCurrentMinion();
        }
    }

    public void setHasAttacked() {
        if (actionOptions.get() == Options.ALL) {
            actionOptions.set(Options.MOVE);
        } else {
            deactivateCurrentMinion();
        }
    }

    public void setHasMovedAndAttacked() {
        deactivateCurrentMinion();
    }

    private void deactivateCurrentMinion() {
        gameState.getActiveMinions().remove(gameState.getCurrentCell().getMinion());
    }
}
