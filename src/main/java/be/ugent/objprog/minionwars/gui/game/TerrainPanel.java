package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.game.CellType;

/**
 * Klein informatief paneel dat terreininformatie toont over een cel zonder minion.
 */
public class TerrainPanel extends CellPanel {

    public TerrainPanel() {
        getChildren().setAll(circularPane, nameLabel);
    }

    public void setCell(Cell cell) {
        CellType type = cell.getType();
        nameLabel.setText(type.getDisplayName());
        circularPane.setCssClass(type.getCssName());
    }
}
