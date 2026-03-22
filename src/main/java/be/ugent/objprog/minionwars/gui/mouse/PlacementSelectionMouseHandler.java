package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.models.PlacementState;
import be.ugent.objprog.minionwars.gui.models.BoardUIState;
import javafx.collections.ObservableSet;

/**
 * {@link MouseHandler} waarmee in de plaatsingsfase een minion van de huidige speler
 * kan worden geselecteerd. Klikken op een geselecteerde cel maakt de selectie ongedaan.
 */
public class PlacementSelectionMouseHandler extends AbstractMouseHandler {

    private final ObservableSet<Cell> selectedCells;
    private final PlacementState placementState;

    public PlacementSelectionMouseHandler(PlacementState placementState, BoardUIState uiState) {
        super(uiState);
        this.selectedCells = uiState.getSelectedCells();
        this.placementState = placementState;
    }

    @Override
    public void cellClicked(Cell cell) {
        if (selectedCells.contains(cell)) {
            selectedCells.remove(cell);
        } else {
            selectedCells.add(cell);
        }
    }

    @Override
    protected boolean canClick(Cell cell) {
        return cell.getOwner() == placementState.getCurrentPlayer() &&
                cell.getMinion() != null;
    }
}
