package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.gui.models.GameUIState;

/**
 * {@link MouseHandler} voor krachten. Toont bij het bewegen op welke cellen
 * de kracht kan worden toegepast en voert de kracht uit bij klikken.
 */
public class PowerMouseHandler implements MouseHandler {

    private final int radius;
    private final GameUIState uiState;

    public PowerMouseHandler(int radius, GameUIState uiState) {
        this.radius = radius;
        this.uiState = uiState;
    }

    @Override
    public void mouseClicked(Cell cell) {
        uiState.applyPower();
    }

    @Override
    public void mouseEntered(Cell cell) {
        uiState.overlayCellsAtDistance(cell.getPosition(), 0, radius, "power");
    }

    @Override
    public void mouseExited() {
        uiState.clearOverlays();
    }
}
