package be.ugent.objprog.minionwars.models;

import be.ugent.objprog.minionwars.game.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * Gemeenschappelijke bovenklasse van de klassen {@code GameState} en {@code PlacementState}.
 * Houdt bij welke speler aan zet is. Delegeert naar een {@link GamePhaseModel}.
 */
abstract class CommonState implements GamePhaseListener {

    private final Player[] players;
    protected int currentPlayerIndex;

    private final List<TurnListener> turnListeners;
    protected final GamePhaseModel gamePhaseModel;

    public CommonState(Player[] players, GamePhaseModel gamePhaseModel) {
        this.gamePhaseModel = gamePhaseModel;
        this.players = players;
        turnListeners = new ArrayList<>();

        addGamePhaseListener(this);
    }

    public void addGamePhaseListener(GamePhaseListener listener) {
        gamePhaseModel.addGamePhaseListener(listener);
    }

    public void addTurnListener(TurnListener listener) {
        turnListeners.add(listener);
    }

    protected void startTurn() {
        for (TurnListener listener : turnListeners) {
            listener.turnStarted(getCurrentPlayer(), getOtherPlayer());
        }
    }

    public Player getCurrentPlayer() {
        return players[currentPlayerIndex];
    }

    public Player getOtherPlayer() {
        return players[1 - currentPlayerIndex];
    }

    public Player[] getPlayers() {
        return players;
    }
}
