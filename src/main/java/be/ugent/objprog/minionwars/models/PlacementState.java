package be.ugent.objprog.minionwars.models;

import be.ugent.objprog.minionwars.game.Player;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * Houdt de toestand bij van het spel tijdens de plaatsingsfase. Laat toe
 * om een {@link TurnListener} te registreren voor beurtwisselingen in deze fase.
 * Houdt de balans bij van de huidige speler.
 */
public class PlacementState extends CommonState {

    private final IntegerProperty balance;
    private final int initialBalance;

    public PlacementState(Player[] players, int initialBalance, GamePhaseModel gamePhaseModel) {
        super(players, gamePhaseModel);
        this.initialBalance = initialBalance;
        balance = new SimpleIntegerProperty(initialBalance);
    }

    /**
     * Geeft de beurt door aan de volgende speler. Na speler 2 wordt automatisch
     * overgegaan naar de spelfase
     */
    public void nextPlayer() {
        if (currentPlayerIndex == 0) {
            currentPlayerIndex = 1;
            balance.set(initialBalance);
            startTurn();
        } else {
            currentPlayerIndex = -1;
            switchToGamePhase(); // nieuwe beurt wordt gestart in die fase
        }
    }

    public IntegerProperty balanceProperty() {
        return balance;
    }

    public int getBalance() {
        return balance.get();
    }

    public void addToBalance(int amount) {
        balance.set(balance.get()+amount);
    }

    @Override
    public void placementPhaseStarted() {
        currentPlayerIndex = 0;
        startTurn();
    }

    @Override
    public void gamePhaseStarted() {
        // wordt niet gebruikt in deze fase
    }

    public void switchToGamePhase() {
        gamePhaseModel.startGamePhase();
    }
}
