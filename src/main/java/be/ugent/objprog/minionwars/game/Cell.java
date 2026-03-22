package be.ugent.objprog.minionwars.game;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * Een cel op de wereld waarop zich eventueel een minion kan bevinden.
 * <p>
 * De minion is een JavaFX-object waarnaar geluisterd kan worden.
 * </p>
 */
public class Cell {

    private final Coordinate position;
    private final CellType type;
    private final Player owner; // Speler voor wie dit een thuisbasis is

    private final ObjectProperty<Minion> minion;

    public Cell(Coordinate position, CellType type, Player owner) {
        this.position = position;
        this.type = type;
        this.owner = owner;
        this.minion = new SimpleObjectProperty<>();
    }

    public Coordinate getPosition() {
        return position;
    }

    /**
     * Kan de gegeven cel in één stap bereikt worden vanuit deze met de gegeven verplaatsingskost?
     */
    public boolean canMoveTo(Cell other, int cost) {
        // moet naburig zijn
        if (position.distance(other.position) != 1) {
            return false;
        }
        // mag geen minion bevatten
        if (other.getMinion() != null) {
            return false;
        }
        // moet begaanbaar zijn en mag niet te veel kosten
         return other.getType().isPassable() && other.getType().getMovementCost() <= cost;
    }

    public CellType getType() {
        return type;
    }

    public Player getOwner() {
        return owner;
    }

    public Minion getMinion() {
        return minion.get();
    }

    public ObjectProperty<Minion> minionProperty() {
        return minion;
    }

    public void removeMinion() {
        minion.get().getOwner().removeMinion();
        this.minion.set(null);
    }

    public void addMinion(Minion minion) {
        this.minion.set(minion);
        minion.getOwner().addMinion();
    }

    /**
     * Kan hier een nieuwe minion geplaatst worden (in de plaatsingsfase)?
     */
    public boolean canPlaceMinion(Player owner) {
        return owner != null && owner == this.owner && minion.get() == null;
    }

    /**
     * Bevat deze cell een minion van de gegeven speler?
     */
    public boolean hasMinionOf(Player player) {
        Minion minion = this.minion.get();
        return minion != null && minion.getOwner() == player;
    }

}
