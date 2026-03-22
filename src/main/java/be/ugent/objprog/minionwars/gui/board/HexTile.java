package be.ugent.objprog.minionwars.gui.board;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.game.Minion;
import be.ugent.objprog.minionwars.game.Player;
import be.ugent.objprog.minionwars.gui.models.BoardUIState;
import javafx.beans.Observable;
import javafx.collections.ObservableList;
import javafx.scene.layout.Region;
import javafx.scene.shape.Polygon;

import static be.ugent.objprog.minionwars.gui.board.Board.TILE_RADIUS;

/**
 * Een tegel op het bord. Bestaat uit een zeshoekige basiscomponent - waar een prent op de achtergrond gezet wordt
 * via CSS - met daarboven een zeshoek die als 'overlay' dient. View van een {@link Cell}.
 */
public class HexTile extends Region {

    private final String cssClass;

    private final Cell cell;
    private final BoardUIState uiState;
    private final Polygon overlayPolygon;

    public HexTile(Cell cell, BoardUIState uiState) {
        this.cell = cell;
        this.uiState = uiState;

        cell.minionProperty().addListener(this::showMinion);
        this.cssClass = cell.getType().getCssName();

        setPrefSize(TILE_RADIUS * Math.sqrt(3), TILE_RADIUS * 2);

        // Omtrek van de tegel is een zeshoek
        Polygon hexagon = new Polygon();
        for (int i = 0; i < 6; i++) {
            double angle = Math.PI / 3 * i;
            hexagon.getPoints().addAll(
                    TILE_RADIUS * Math.sqrt(3) / 2 + TILE_RADIUS * Math.sin(angle),
                    TILE_RADIUS + TILE_RADIUS * Math.cos(angle)
            );
        }
        setClip(hexagon);

        overlayPolygon = new Polygon();
        overlayPolygon.getPoints().addAll(hexagon.getPoints());
        getChildren().add(overlayPolygon);

        this.uiState.getSelectedCells().addListener(this::showSelected);

        setOnMouseClicked(ev -> uiState.getMouseHandler().mouseClicked(getCell()));
        setOnMouseEntered(ev -> uiState.getMouseHandler().mouseEntered(getCell()));
        setOnMouseExited(ev -> uiState.getMouseHandler().mouseExited());

        uiState.getCellsWithOverlay().addListener(this::showOverlay);

        uiState.highlightedCellProperty().addListener(this::showHighlight);

    }

    /**
     * Wordt uitgevoerd telkens wanneer de geselecteerde cellen veranderen
     */
    private void showSelected(Observable ignored) {
        if (uiState.getSelectedCells().contains(cell)) {
            overlayPolygon.getStyleClass().add("selected");
        } else {
            overlayPolygon.getStyleClass().removeAll("selected", "active", "hover");
        }
    }

    /**
     * Wordt uitgevoerd telkens wanneer de lijst met cellen met overlay verandert
     */
    private void showOverlay(Observable ignored) {
        overlayPolygon.getStyleClass().removeIf(s -> s.startsWith("overlay-"));
        if (uiState.getCellsWithOverlay().contains(cell)) {
            overlayPolygon.getStyleClass().add("overlay-" + uiState.getOverlayType());
        }
    }

    /**
     * Wordt uitgevoerd telkens wanneer de minion op de cel verandert
     */
    private void showMinion(Observable ignored) {
        getStyleClass().removeIf(s -> s.startsWith("minion")); // verwijdert prent en het feit dat er een minion op staat
        Minion newMinion = cell.getMinion();
        if (newMinion != null) {
            // er werd een minion toegevoegd
            getStyleClass().addAll(newMinion.getMinionType().cssName(), "minion");
        } else {
            // er werd een (mogelijk vijandige) minion verwijderd
            overlayPolygon.getStyleClass().remove("enemy");
        }
    }

    /**
     * Wordt uitgevoerd telkens wanneer de highlight verandert, als de muis
     * de cel binnenkomt of buitengaat.
     */
    public void showHighlight(Observable ignored) {
        ObservableList<String> styles = overlayPolygon.getStyleClass();
        styles.removeAll("hover", "active");
        if (uiState.getHighlightedCell() == cell) {
            styles.add("hover");
            if (uiState.isPositiveHighlight()) {
                styles.add("active");
            }
        }
    }

    /**
     * X-coordinaat van de tegel. Dit is de gecorrigeerde waarde - ½ toegevoegd bij oneven y.
     * Te gebruiken bij layout van de wereld.
     */
    public double getCorrectedX() {
        return cell.getPosition().correctedX();
    }

    /**
     * Y-coordinaat van de tegel. Te gebruiken bij layout van de wereld.
     */
    public double getY() {
        return cell.getPosition().y();
    }

    public Cell getCell() {
        return cell;
    }


    /**
     * Verwijder alle (CSS-)informatie over deze tegel. Gebeurt bij een
     * beurtwissel in de plaatsingsfase.
     */
    public void resetFully() {
        getStyleClass().setAll("hex-tile", cssClass);
        overlayPolygon.getStyleClass().clear();
    }

    /**
     * Verwijder alle (CSS-)informatie over deze tegel, behalve
     * welke minion erop aanwezig is en of dit een vijand is of niet.
     * Gebeurt bij een beurtwissel in de spelfase
     */
    public void reset(Player currentPlayer) {
        resetFully();
        Minion minion = getCell().getMinion();
        if (minion != null) {
            getStyleClass().addAll("minion", minion.getMinionType().cssName());
            if (minion.getOwner() != currentPlayer) {
                overlayPolygon.getStyleClass().add("enemy");
            }
        }
    }
}
