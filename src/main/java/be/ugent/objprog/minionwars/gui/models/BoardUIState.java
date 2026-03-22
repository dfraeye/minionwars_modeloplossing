package be.ugent.objprog.minionwars.gui.models;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.game.Coordinate;
import be.ugent.objprog.minionwars.game.Player;
import be.ugent.objprog.minionwars.game.World;
import be.ugent.objprog.minionwars.gui.mouse.MouseHandler;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableSet;

/**
 * Verzamelt alle achterliggende modellen voor het gedeelte van de gebruikersinterface dat betrekking heeft op het spelbord
 * <ul>
 *     <li>Overlays</li>
 *     <li>Geselecteerde cellen</li>
 *     <li>Cel die wordt gehighlight</li>
 * </ul>
 * Bevat ook de {@link MouseHandler} die gebruikt wordt om muisgebeurtenissen op te vangen.
 * <p>Wordt gebruikt zowel in de plaatsings-als in de spelfase</p>
 */
public class BoardUIState {

    private final World world;

    private String overlayType;

    private final ObservableSet<Cell> cellsWithOverlay;
    private final ObservableSet<Cell> selectedCells;
    private final ObjectProperty<Cell> highlightedCell;
    private boolean positiveHighlight;

    private MouseHandler mouseHandler;

    public BoardUIState(World world) {
        this.world = world;
        this.cellsWithOverlay = FXCollections.observableSet();
        this.selectedCells = FXCollections.observableSet();
        this.highlightedCell = new SimpleObjectProperty<>(null);
        this.positiveHighlight = true;
        clearAll();
    }

    /**
     * Wist overlays, highlights en selecties.
     */
    public void clearAll() {
        cellsWithOverlay.clear();
        selectedCells.clear();
        highlightedCell.set(null);
        overlayType = null;
    }

    public ObservableSet<Cell> getSelectedCells() {
        return selectedCells;
    }

    public ObservableSet<Cell> getCellsWithOverlay() {
        return cellsWithOverlay;
    }

    public String getOverlayType() {
        return overlayType;
    }

    public ObjectProperty<Cell> highlightedCellProperty() {
        return highlightedCell;
    }

    public Cell getHighlightedCell() {
        return highlightedCell.get();
    }

    public void setHighlightedCell(Cell cell) {
        highlightedCell.set(cell);
    }

    public void setPositiveHighlight(boolean positiveHighlight) {
        this.positiveHighlight = positiveHighlight;
    }

    public boolean isPositiveHighlight() {
        return positiveHighlight;
    }

    public MouseHandler getMouseHandler() {
        return mouseHandler;
    }

    public void setMouseHandler(MouseHandler mouseHandler) {
        this.mouseHandler = mouseHandler;
    }

    /**
     * Heeft de aangegeven cel een overlay?
     */
    public boolean cellHasOverlay(Cell cell) {
        return cellsWithOverlay.contains(cell);
    }

    /**
     * Toont een overlay voor alle cellen die home base vormen
     * van de gegeven speler.
     */
    public void overlayCellsOwnedBy(Player player) {
        overlayType = "home";
        cellsWithOverlay.clear();
        for (Cell cell : world) {
            if (cell.getOwner() == player) {
                cellsWithOverlay.add(cell);
            }
        }
    }

    /**
     * Toont een overlay voor alle cellen waarvan de afstand tot de
     * gegeven cell in het gegeven inclusief bereik ligt. Wordt gebruikt bij aanval en bij kracht.
     */
    public void overlayCellsAtDistance(Coordinate center, int min, int max, String overlayType) {
        this.overlayType = overlayType;
        cellsWithOverlay.clear();
        for (Cell cell : world) {
            int d = center.distance(cell.getPosition());
            if (d >= min && d <= max) {
                cellsWithOverlay.add(cell);
            }
        }
    }

    /**
     * Toont een overlay voor alle cellen die bereikbaar zijn vanuit de gegeven cel, met de gegeven kost.
     */
    public void overlayCellsReachable(Cell origin, int movement) {
        this.overlayType = "move";
        cellsWithOverlay.clear();
        if (movement > 0) {
            cellsWithOverlay.addAll(world.reachableCells(origin, movement));
        }
    }

}
