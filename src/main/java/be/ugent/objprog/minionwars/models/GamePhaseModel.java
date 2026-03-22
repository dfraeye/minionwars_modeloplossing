package be.ugent.objprog.minionwars.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Model dat bijhoudt in welke van de fases van het spel we ons bevinden: plaatsingfase of spelfase.
 * Laat toe om een {@link GamePhaseListener} te registreren.
 */
public class GamePhaseModel {

    private final List<GamePhaseListener> gamePhaseListeners;

    public GamePhaseModel() {
        gamePhaseListeners = new ArrayList<>();
    }

    public void addGamePhaseListener(GamePhaseListener listener) {
        gamePhaseListeners.add(listener);
    }

    /**
     * Breng luisteraars op de hoogte dat de plaatsingfase gestart is.
     */
    public void startPlacementPhase() {
        for (GamePhaseListener listener : gamePhaseListeners) {
            listener.placementPhaseStarted();
        }
    }

    /**
     * Breng luisteraars op de hoogte dat de spelfase gestart is.
     */
    public void startGamePhase() {
        for (GamePhaseListener listener : gamePhaseListeners) {
            listener.gamePhaseStarted();
        }
    }

}
