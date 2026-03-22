package be.ugent.objprog.minionwars.gui.common;

import be.ugent.objprog.minionwars.game.Player;
import be.ugent.objprog.minionwars.models.TurnListener;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

/**
 * Gemeenschappelijke bovenklasse van de hoofding van een menu-paneel
 */
public class MenuHeader extends HBox implements TurnListener {

    protected final Label nameLabel;
    protected final Label infoLabel;

    public MenuHeader() {
        getStyleClass().add("menu-header");

        this.nameLabel = new Label("(unknown)");
        nameLabel.getStyleClass().add("name");
        HBox.setHgrow(nameLabel, Priority.ALWAYS);
        infoLabel = new Label();
        infoLabel.getStyleClass().add("info");
        getChildren().addAll(nameLabel, infoLabel);
    }

    @Override
    public void turnStarted(Player player, Player ignored) {
        nameLabel.setText(player.getName());
    }
}
