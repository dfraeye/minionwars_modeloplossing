package be.ugent.objprog.minionwars.gui.placement;

import be.ugent.objprog.minionwars.Game;
import be.ugent.objprog.minionwars.game.MinionType;
import be.ugent.objprog.minionwars.gui.models.PlacementUIState;
import be.ugent.objprog.minionwars.models.PlacementState;
import be.ugent.objprog.minionwars.gui.common.MenuPanel;
import javafx.beans.Observable;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Menupaneel voor de plaatsingsfase. Bevat een lijst van minion types waaruit kan gekozen worden.
 * <p>Controleert ook welke mouse handler gebruikt wordt,
 * afhankelijk van of er een miniontype geselecteerd is of niet. Drukken op de 'einde beurt'-knop gaat over
 * naar de volgende speler, mits er minstens 1 minion geplaatst is.</p>
 */
public class MinionTypeMenuPanel extends MenuPanel {

    private final PlacementUIState uiState;
    private final Alert alert;

    private final PlacementState placementState;

    public MinionTypeMenuPanel(Game game, PlacementUIState uiState) {

        this.uiState = uiState;
        this.placementState = game.getPlacementState();

        VBox minionPanels = new VBox();
        for (MinionType minionType : game.getMinionTypeList()) {
            minionPanels.getChildren().add(new MinionTypePanel(minionType, placementState, uiState.selectedMinionTypeProperty()));
        }

        ScrollPane scrollPane = new ScrollPane(minionPanels);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        Button button = new Button("Einde beurt");
        button.setOnAction(this::doNextPlayerButton);

        alert = new Alert(Alert.AlertType.WARNING, "Je moet minstens 1 minion plaatsen voor je je beurt kan beeindigen.");
        alert.setTitle("Geen minions geplaatst");
        alert.setHeaderText("Opgelet!");

        getChildren().addAll(
                new MinionTypeMenuHeader(placementState),
                scrollPane,
                new HBox(button)  // in HBOx omdat knop horizontaal moet gecentreerd worden
        );

        uiState.selectedMinionTypeProperty().addListener(this::minionTypeChanged);
        minionTypeChanged(null); // initializeer mouse handler
    }

    public void minionTypeChanged(Observable ignored) {
        if (uiState.getSelectedMinionType() == null) {
            uiState.setSelectMouseHandler();
        } else {
            uiState.setPlaceMouseHandler();
        }
    }

    private void doNextPlayerButton(ActionEvent ignored) {
        if (placementState.getCurrentPlayer().getMinionCount() > 0) {
            placementState.nextPlayer();
        } else {
            alert.showAndWait();
        }
    }
}
