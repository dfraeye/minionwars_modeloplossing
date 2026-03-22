package be.ugent.objprog.minionwars.game;

import javafx.collections.FXCollections;
import javafx.collections.ObservableSet;

/**
 * Stel een speler voor. Houdt de naam bij van de speler, hoeveel minions de speler nog heeft,
 * en hoeveel krachten de speler al heeft gebruikt.
 */
public class Player {

    private final String name;
    private int minionCount;
    private final ObservableSet<Power> powersUsed;

    public Player(String name) {
        this.name = name;
        this.minionCount = 0;
        this.powersUsed = FXCollections.observableSet();
    }

    public String getName() {
        return name;
    }

    public void removeMinion() {
        minionCount--;
    }

    public void addMinion() {
        minionCount++;
    }

    public int getMinionCount() {
        return minionCount;
    }

    /**
     * De krachten die deze speler al heeft gebruikt tijdens het spel.
     */
    public ObservableSet<Power> getPowersUsed() {
        return powersUsed;
    }
}
