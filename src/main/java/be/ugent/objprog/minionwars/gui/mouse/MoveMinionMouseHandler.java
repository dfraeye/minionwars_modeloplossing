package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.gui.models.GameUIState;

/**
 * {@link MouseHandler} waarmee een minion kan worden verplaatst.
 */
public class MoveMinionMouseHandler extends AbstractUIModelMouseHandler {

    public MoveMinionMouseHandler(GameUIState uiState) {
        super(uiState);
    }

    @Override
    protected boolean canClick(Cell cell) {
        return uiState.cellHasOverlay(cell);
        // voor het gemak en efficiëntie kijken we naar de overlay in de
        // plaats van dit opnieuw te berekenen
    }

    @Override
    protected void cellClicked(Cell cell) {
        uiState.moveCurrentMinionTo(cell);
    }
}
