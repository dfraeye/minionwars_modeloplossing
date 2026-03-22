package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.game.Minion;
import be.ugent.objprog.minionwars.game.MinionType;
import be.ugent.objprog.minionwars.gui.common.DetailsPanel;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Toont informatie over een cel waarop een minion staat.
 */
class MinionPanel extends CellPanel {

    private final Label terrainLabel;
    private final Label healthLabel;
    private final Label attackLabel;

    public MinionPanel() {
        terrainLabel = new Label(""); // tekst wordt later aangepast
        healthLabel = new Label("");
        healthLabel.getStyleClass().add("defence");
        attackLabel = new Label("");
        attackLabel.getStyleClass().add("attack");

        VBox infoPane = new VBox(nameLabel, terrainLabel);
        HBox.setHgrow(infoPane, Priority.ALWAYS);

        VBox statisticsPane = new VBox(healthLabel, attackLabel);
        statisticsPane.getStyleClass().add("properties");
        getStylesheets().add(DetailsPanel.class.getResource("details-panel.css").toExternalForm());
        getChildren().setAll(circularPane, infoPane, statisticsPane);

    }

    public void setCell(Cell cell) {
        Minion minion = cell.getMinion();
        MinionType minionType = minion.getMinionType();

        circularPane.setCssClass(minionType.cssName());
        nameLabel.setText(minionType.name());
        terrainLabel.setText(cell.getType().getDisplayName());
        setMinionStatus(minion);
    }

    public void setMinionStatus(Minion minion) {
        healthLabel.setText(minion.getHealthString());
        attackLabel.setText("" + minion.getAttack());
    }
}
