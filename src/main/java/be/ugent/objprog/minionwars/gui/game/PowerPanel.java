package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.game.*;
import be.ugent.objprog.minionwars.gui.common.DetailsPanel;
import be.ugent.objprog.minionwars.models.GameState;
import be.ugent.objprog.minionwars.models.TurnListener;
import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.beans.property.ObjectProperty;
import javafx.collections.ObservableSet;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Toont de details van een {@link Power} in het {@link PowerListPanel}
 */
class PowerPanel extends DetailsPanel<Power> implements TurnListener {

    public PowerPanel(Power power, GameState gameState, ObjectProperty<Power> selectedPower) {
        super(power, selectedPower);

        Label nameLabel = new Label(power.description());
        nameLabel.getStyleClass().add("name");

        VBox infoPane = new VBox(nameLabel);
        HBox.setHgrow(infoPane, Priority.ALWAYS);

        Pane powerImage = new Pane();
        powerImage.getStyleClass().addAll("image-pane", power.name());
        powerImage.setPrefSize(64, 64);

        Label attackLabel = new Label("" + power.value());
        attackLabel.getStyleClass().add(power.name().equals("heal") ? "defence" : "attack");
        Label rangeLabel = new Label("" + power.radius());
        rangeLabel.getStyleClass().add("range");
        VBox properties = new VBox(attackLabel, rangeLabel);
        properties.getStyleClass().add("properties");

        Effect effect = power.effect();
        if (effect != null) {
            infoPane.getChildren().add(new Label(
                    "Effect: " + power.effect().getType().description()
            ));
            Label durationLabel = new Label("" + effect.getType().duration());
            durationLabel.getStyleClass().add("duration");
            properties.getChildren().add(durationLabel);
        }

        getChildren().setAll(powerImage, infoPane, properties);

        for (Player player : gameState.getPlayers()) {
            player.getPowersUsed().addListener(
                    (Observable ignored) -> playerPowersChanged(gameState.getCurrentPlayer())
            );
        }
        gameState.addTurnListener(this);
    }

    private void playerPowersChanged(Player player) {
        ObservableSet<Power> powersUsed = player.getPowersUsed();
        setDisable(powersUsed.size() >= 2 || powersUsed.contains(item));
    }

    @Override
    public void turnStarted(Player player, Player ignored) {
        playerPowersChanged(player);
    }
}
