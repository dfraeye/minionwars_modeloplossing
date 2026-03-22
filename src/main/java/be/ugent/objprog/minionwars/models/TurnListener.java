package be.ugent.objprog.minionwars.models;

import be.ugent.objprog.minionwars.game.Player;

/**
 * Klassen die deze interface implementeren worden op de hoogte gehouden
 * wanneer de spelers van beurt veranderen. Moeten afzonderlijk geregistreerd worden
 * bij {@link PlacementState} of {@link GameState} klasse al naargelang de fase waarin ze
 * gebruikt worden.
 */
public interface TurnListener {

    /**
     * Wordt opgeroepen wanneer de beurt van de speler begint.
     */
    void turnStarted(Player player, Player opponent);

}
