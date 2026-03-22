package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.gui.models.GameUIState;

/**
 * Gemeenschappelijke bovenklasse van alle mouse handlers die een {@link GameUIState} gebruiken.
 */
abstract class AbstractUIModelMouseHandler extends AbstractMouseHandler {

    protected final GameUIState uiState;

    public AbstractUIModelMouseHandler(GameUIState uiState) {
        super(uiState.getBoardUIModel());
        this.uiState = uiState;
    }
}
