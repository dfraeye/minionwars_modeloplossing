package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.gui.models.GameUIState;
import javafx.collections.ObservableSet;

/**
 * {@link MouseHandler} voor het selecteren van een cel tijdens de
 * spelfase. Klikken op een cel selecteert deze, en nogmaals klikken
 * maakt de selectie ongedaan.
 */
public class GameSelectionMouseHandler extends AbstractUIModelMouseHandler {

    public GameSelectionMouseHandler(GameUIState uiState) {
        super(uiState);
    }

    @Override
    public void cellClicked(Cell cell) {
        ObservableSet<Cell> selectedCells = uiState.getSelectedCells();
        if (selectedCells.contains(cell)) {
            selectedCells.remove(cell);
        } else {
            selectedCells.clear();
            selectedCells.add(cell);
        }
    }

    public boolean canClick(Cell cell) {
        return true;
    }

}
