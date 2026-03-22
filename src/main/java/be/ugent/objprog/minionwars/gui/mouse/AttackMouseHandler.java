package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.models.GameState;
import be.ugent.objprog.minionwars.gui.models.GameUIState;

/**
 * {@link MouseHandler} waarmee een minion een aanval kan doen op een andere minion.
 */
public class AttackMouseHandler extends AbstractUIModelMouseHandler{

    private final GameState gameState;

    public AttackMouseHandler(GameUIState uiState, GameState gameState) {
        super(uiState);
        this.gameState = gameState;
    }

    @Override
    protected boolean canClick(Cell cell) {
        return cell.hasMinionOf(gameState.getOtherPlayer()) &&
                uiState.cellHasOverlay(cell);
        // voor het gemak en efficiëntie kijken we naar de overlay in de
        // plaats van dit opnieuw te berekenen
    }

    @Override
    protected void cellClicked(Cell cell) {
        uiState.attackMinionAt(cell);
    }
}
