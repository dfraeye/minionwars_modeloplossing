package be.ugent.objprog.minionwars.gui.placement;

import be.ugent.objprog.minionwars.models.PlacementState;
import be.ugent.objprog.minionwars.gui.common.MenuHeader;

/**
 * Hoofding van het menu-paneel in de plaatsingsfase. Toont de naam van de speler en het huidige saldo.
 */
class MinionTypeMenuHeader extends MenuHeader {

    public MinionTypeMenuHeader(PlacementState placementState) {
        placementState.balanceProperty().subscribe(
                ignored -> infoLabel.setText("" + placementState.getBalance())
        );
        placementState.addTurnListener(this); // toont naam v/d speler
    }

}
