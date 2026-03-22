package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.gui.models.BoardUIState;

/**
 * Gemeenschappelijke bovenklasse van alle MouseHandlers. Implementaties
 * hoeven enkel de methodes {@link #canClick(Cell)} en {@link #cellClicked(Cell)} te implementeren.
 */
abstract class AbstractMouseHandler implements MouseHandler {

    private final BoardUIState uiState;

    AbstractMouseHandler(BoardUIState uiState) {
        this.uiState = uiState;
    }

    /**
     * Geeft aan of het toegelaten is om op de gegeven cel te klikken.
     */
    protected abstract boolean canClick(Cell cell);

    /**
     * Wat er moet gebeuren wanneer er op de cel hgeklikt wordt.
     */
    protected abstract void cellClicked(Cell cell);

    @Override
    public void mouseEntered(Cell cell) {
        uiState.setPositiveHighlight(canClick(cell)); // moet eerst!
        uiState.setHighlightedCell(cell);
    }

    @Override
    public void mouseExited() {
        uiState.setHighlightedCell(null);
    }

    @Override
    public void mouseClicked(Cell cell) {
        if (canClick(cell)) {
            cellClicked(cell);
        }
    }
}
