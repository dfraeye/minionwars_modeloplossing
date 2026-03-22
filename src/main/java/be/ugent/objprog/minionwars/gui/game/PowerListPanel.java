package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.Game;
import be.ugent.objprog.minionwars.game.*;
import be.ugent.objprog.minionwars.gui.models.GameUIState;
import javafx.beans.property.ObjectProperty;
import javafx.scene.layout.VBox;

/**
 * Krachtenmenu dat getoond wordt wanneer de Kracht-knop is ingedrukt.
 * (Het alternatief is een {@link StandardGamePanel}.)
 */
class PowerListPanel extends VBox {

    private final GameUIState uiState;

    public PowerListPanel(Game game, GameUIState uiState) {
        this.uiState = uiState;
        ObjectProperty<Power> selectedPower = uiState.selectedPowerProperty();
        for (Power power : game.getPowerList()) {
            getChildren().add(new PowerPanel(power, game.getGameState(), selectedPower));
        }
        selectedPower.addListener(ignored -> resetUI());
    }

    /**
     * Stel overlays en mouse handler opnieuw in wanneer dit paneel zichtbaar wordt.
     */
    public void resetUI () {
        uiState.clearOverlays();
        Power power = uiState.getSelectedPower();
        if (power != null) {
            uiState.setPowerMouseHandler(power.radius());
        } else {
            uiState.setNullMouseHandler();
        }
    }
}
