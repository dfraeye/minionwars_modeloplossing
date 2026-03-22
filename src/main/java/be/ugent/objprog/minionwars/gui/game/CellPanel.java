package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.gui.common.CircularPane;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/**
 * Toont informatie over een cel waarop geen minion staat. Gemeenschappelijke bovenklasse van
 * MinionPanel en TerrainPanel.
 */
public abstract class CellPanel extends HBox {

    protected final CircularPane circularPane;
    protected final Label nameLabel;

    public CellPanel() {
        this.circularPane = new CircularPane(32, "none"); // style class wordt later aangepast
        this.nameLabel = new Label(""); // tekst wordt later aangepast
        nameLabel.getStyleClass().add("name");
    }
}
