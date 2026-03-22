package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.*;
import be.ugent.objprog.minionwars.gui.models.PlacementUIState;
import be.ugent.objprog.minionwars.models.PlacementState;
import javafx.beans.property.ObjectProperty;

/**
 * {@link MouseHandler} waarmee een minion wordt geplaatst in de plaatsingsfase.
 */
public class PlaceMinionMouseHandler extends AbstractMouseHandler {

    private final ObjectProperty<MinionType> selectedMinionType;
    private final PlacementState placementState;

    public PlaceMinionMouseHandler(PlacementState placementState, PlacementUIState uiState) {
        super(uiState.getBoardUIModel());
        this.selectedMinionType = uiState.selectedMinionTypeProperty();
        this.placementState = placementState;
    }

    @Override
    public void cellClicked(Cell cell) {
        MinionType minionType = selectedMinionType.get();
        if (minionType != null) {
            cell.addMinion(new Minion(minionType, placementState.getCurrentPlayer()));
            placementState.addToBalance(- minionType.cost());
            selectedMinionType.set(null);
        }
    }

    @Override
    protected boolean canClick(Cell cell) {
        return cell.canPlaceMinion(placementState.getCurrentPlayer());
    }

}
