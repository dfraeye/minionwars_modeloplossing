package be.ugent.objprog.minionwars.gui.models;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.game.Coordinate;
import be.ugent.objprog.minionwars.gui.mouse.MouseHandler;
import javafx.collections.ObservableSet;

/**
 * Gemeenschappelijke bovenklasse van de twee 'UI state'-klassen.
 * Verzorgt de delegatie naar het {@link BoardUIState}.
 */
public abstract class CommonUIState {

    private final BoardUIState delegate;

    public CommonUIState(BoardUIState delegate) {
        this.delegate = delegate;
    }

    public BoardUIState getBoardUIModel() {
        return delegate;
    }

    public ObservableSet<Cell> getCellsWithOverlay() {
        return delegate.getCellsWithOverlay();
    }

    public ObservableSet<Cell> getSelectedCells() {
        return delegate.getSelectedCells();
    }

    public void clearAll() {
        delegate.clearAll();
    }

    public void setHighlightedCell (Cell cell) {
        delegate.setHighlightedCell(cell);
    }

    protected void setMouseHandler(MouseHandler mouseHandler) {
        delegate.setMouseHandler(mouseHandler);
    }

    public void clearOverlays() {
        delegate.getCellsWithOverlay().clear();
    }

    public boolean cellHasOverlay (Cell cell) {
        return delegate.cellHasOverlay(cell);
    }

    /**
     * Toont een overlay voor alle cellen waarvan de afstand tot de
     * gegeven cell in het gegeven inclusief bereik ligt. Wordt gebruikt bij aanval en bij kracht.
     */
    public void overlayCellsAtDistance(Coordinate center, int min, int max, String overlayType) {
        delegate.overlayCellsAtDistance(center, min, max, overlayType);
    }

    /**
     * Toont een overlay voor alle cellen die bereikbaar zijn vanuit de gegeven cel, met de gegeven kost.
     */
    public void overlayCellsReachable(Cell origin, int movement) {
        delegate.overlayCellsReachable(origin, movement);
    }


}
