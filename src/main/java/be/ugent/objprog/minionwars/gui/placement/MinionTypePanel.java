package be.ugent.objprog.minionwars.gui.placement;

import be.ugent.objprog.minionwars.game.MinionType;
import be.ugent.objprog.minionwars.models.PlacementState;
import be.ugent.objprog.minionwars.gui.common.CircularPane;
import be.ugent.objprog.minionwars.gui.common.DetailsPanel;
import javafx.beans.property.ObjectProperty;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

class MinionTypePanel extends DetailsPanel<MinionType> {

    public MinionTypePanel(MinionType minionType, PlacementState placementState, ObjectProperty<MinionType> selectedMinionType) {

        super(minionType, selectedMinionType);

        Label nameLabel = new Label(minionType.name());
        nameLabel.getStyleClass().add("name");
        HBox.setHgrow(nameLabel, Priority.ALWAYS);

        Label coinLabel = new Label("" + minionType.cost());
        coinLabel.getStyleClass().add("coin");
        Label attackLabel = new Label("" + minionType.attack());
        attackLabel.getStyleClass().add("attack");
        Label shieldLabel = new Label("" + minionType.defence());
        shieldLabel.getStyleClass().add("defence");
        VBox properties = new VBox(coinLabel, attackLabel, shieldLabel);
        properties.getStyleClass().add("properties");

        getChildren().addAll(
                new CircularPane(32, minionType.cssName()),
                nameLabel,
                properties
        );

        placementState.balanceProperty().addListener(ignored ->
                setDisable(placementState.getBalance() < this.item.cost())
        );
    }
}
