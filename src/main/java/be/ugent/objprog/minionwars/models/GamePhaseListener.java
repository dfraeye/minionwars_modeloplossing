package be.ugent.objprog.minionwars.models;

/**
 * Klassen die deze interface implementeren, worden op de hoogte gehouden wanneer het spel van fase verandert. I.h.b.,
 * voor fase 2 en 3. Deze luisteraars worden geregistreerd in de GameState.
 */
public interface GamePhaseListener {

    /**
     * Wordt opgeroepen wanneer de fase 2 van het spel start.
     */
    void placementPhaseStarted();

    /**
     * Wordt opgeroepen wanneer de fase 3 van het spel start.
     */
    void gamePhaseStarted();
}
