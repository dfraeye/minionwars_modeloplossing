package be.ugent.objprog.minionwars.gui.models;

import be.ugent.objprog.minionwars.game.Minion;

/**
 * Wordt op de hoogte gebracht wanneer de huidige speler tijdens de spelfase een
 * (actieve) minion kiest met de bedoeling die te verplaatsen of ermee aan te vallen.
 * <p>
 * Wordt ook verwittigd wanneer de positie of de (gezondheids)status van die
 * minion verandert.
 */
public interface MinionPickedListener {

    void minionPicked(Minion minion);
}
