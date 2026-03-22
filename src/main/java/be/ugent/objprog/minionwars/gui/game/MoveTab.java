package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.gui.models.GameUIState;
import be.ugent.objprog.minionwars.models.GameState;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

class MoveTab extends ActionTab {

    protected MoveTab(GameState gameState, GameUIState uiState) {
        super(gameState, uiState, "Verplaats");
        Button declineMoveButton = new Button("Blijf staan");
        setContent(
                new VBox(
                        new Label("Klik op één van de opgelichte velden om ernaar te verplaatsen, of kies om te blijven staan."),
                        declineMoveButton
                )
        );
        gameState.actionOptions().addListener(ignored -> setDisable(gameState.actionOptions().moveDenied()));
        declineMoveButton.setOnAction(ignored -> gameState.declineMove());
    }

    @Override
    protected void changeOverlays() {
        Cell cell = gameState.getCurrentCell();
        uiState.overlayCellsReachable(cell, cell.getMinion().getMovement());
    }

    @Override
    protected void setMouseHandler() {
        uiState.setMoveMouseHandler();
    }
}
