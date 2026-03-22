package be.ugent.objprog.minionwars.game;

/**
 * Type van een cel.
 */
public enum CellType {

    // Opgelet: de namen zijn zo gekozen dat ze precies overeenkomen met de namen
    // van de XML-elementen en de bestandsnamen van de afbeeldingen, maar dan
    // in hoofdletters
    DIRT ("Aarde", 1, true, true),
    FOREST ("Bos", 2, true, true),
    WATER ("Water", 0, false, false),
    MOUNTAINS ("Bergen", 1, true, false);

    private final String displayName; // naam van het cell type in de GUI
    private final int movementCost;   // kost om over deze cel te bewegen
    private final boolean passable;
    private final boolean canAttack;

    CellType(String displayName, int movementCost, boolean passable, boolean canAttack) {
        this.displayName = displayName;
        this.movementCost = movementCost;
        this.passable = passable;
        this.canAttack = canAttack;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCssName() {
        return name().toLowerCase();
    }

    public boolean isPassable() {
        return passable;
    }

    public boolean allowsAttack() {
        return canAttack;
    }

    public int getMovementCost() {
        return movementCost;
    }
}
