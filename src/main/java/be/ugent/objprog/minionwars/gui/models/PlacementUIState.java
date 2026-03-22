package be.ugent.objprog.minionwars.gui.models;

import be.ugent.objprog.minionwars.game.MinionType;
import be.ugent.objprog.minionwars.models.PlacementState;
import be.ugent.objprog.minionwars.gui.mouse.MouseHandler;
import be.ugent.objprog.minionwars.gui.mouse.PlaceMinionMouseHandler;
import be.ugent.objprog.minionwars.gui.mouse.PlacementSelectionMouseHandler;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * Verzamelt modellen die gebruikt worden in de plaatsingsfase. In essentie
 * is dit een uitbreiding van een (bestaande) BoardUIState met een model
 * dat bijhoudt welk miniontype er in het menu is geselecteerd.
 */
public class PlacementUIState extends CommonUIState {

    private final ObjectProperty<MinionType> selectedMinionType;
    private final MouseHandler selectionMouseHandler;
    private final MouseHandler placeMinionMouseHandler;

    public PlacementUIState(PlacementState placementState, BoardUIState boardUIState) {
        super(boardUIState);
        this.selectedMinionType = new SimpleObjectProperty<>(null);

        this.selectionMouseHandler = new PlacementSelectionMouseHandler(placementState, boardUIState);
        this.placeMinionMouseHandler = new PlaceMinionMouseHandler(placementState, this);
    }

    public ObjectProperty<MinionType> selectedMinionTypeProperty() {
        return selectedMinionType;
    }

    public MinionType getSelectedMinionType() {
        return selectedMinionType.get();
    }

    public void setSelectMouseHandler() {
        setMouseHandler(selectionMouseHandler);
    }

    public void setPlaceMouseHandler() {
        setMouseHandler(placeMinionMouseHandler);
    }
}
