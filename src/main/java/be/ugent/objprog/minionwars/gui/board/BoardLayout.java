package be.ugent.objprog.minionwars.gui.board;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.Region;

/**
 * Bovenklasse van {@link Board} die enkel verantwoordelijk is voor de layout van
 * de tegels op het bord.
 * <p>Behoort (nog) niet tot de leerstof. Zie API van Parent voor meer informatie over
 *     hoe layout werkt in JavaFX.</p>
 */
class BoardLayout extends Region {

    static final double TILE_RADIUS = 60.0;

    private static final double TILE_WIDTH = TILE_RADIUS * Math.sqrt(3);
    private static final double TILE_VERTICAL_OFFSET = TILE_RADIUS * 1.5;

    @Override
    protected void layoutChildren() {
        super.layoutChildren();
        Insets insets = getInsets();
        for (Node node : getChildren()) {
            HexTile tile = (HexTile) node;
            double xPos = tile.getCorrectedX() * TILE_WIDTH + insets.getLeft();
            double yPos = tile.getY() * TILE_VERTICAL_OFFSET + insets.getTop();
            tile.relocate(xPos, yPos);
        }
    }

    @Override
    protected double computePrefHeight(double v) {
        double maxY = 0;
        for (Node node : getChildren()) {
            HexTile tile = (HexTile) node;
            if (tile.getY() > maxY) {
                maxY = tile.getY();
            }
        }
        Insets insets = getInsets();
        return TILE_VERTICAL_OFFSET * maxY + 2 * TILE_RADIUS +
               insets.getBottom() + insets.getTop();
    }

    @Override
    protected double computePrefWidth(double v) {
        double maxX = 0;
        for (Node node : getChildren()) {
            HexTile tile = (HexTile) node;
            if (tile.getCorrectedX() > maxX) {
                maxX = tile.getCorrectedX();
            }
        }
        Insets insets = getInsets();
        return TILE_WIDTH * (maxX + 1.0) + insets.getLeft() + insets.getRight();
    }

}
