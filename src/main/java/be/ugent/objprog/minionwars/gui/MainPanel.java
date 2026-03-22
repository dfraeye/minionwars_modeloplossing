package be.ugent.objprog.minionwars.gui;

import be.ugent.objprog.minionwars.Game;
import be.ugent.objprog.minionwars.game.*;
import be.ugent.objprog.minionwars.gui.board.Board;
import be.ugent.objprog.minionwars.gui.game.GameMenuPanel;
import be.ugent.objprog.minionwars.gui.models.GameUIState;
import be.ugent.objprog.minionwars.gui.models.BoardUIState;
import be.ugent.objprog.minionwars.gui.placement.MinionTypeMenuPanel;
import be.ugent.objprog.minionwars.gui.models.PlacementUIState;
import be.ugent.objprog.minionwars.models.GamePhaseListener;
import be.ugent.objprog.minionwars.models.PlacementState;
import javafx.collections.ObservableSet;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

/**
 * Hoofdvenster. Bevat een menupaneel en een spelbord.
 * <p>De delete-toets wordt hier behandeld.</p>
 */
public class MainPanel extends HBox implements GamePhaseListener {

    private final MinionTypeMenuPanel minionTypeMenuPanel;
    private final GameMenuPanel gameMenuPanel;

    private final BoardUIState boardUIState;
    private final PlacementState placementState; // wordt gebruikt door de delete key

    public MainPanel(Game game) {
        placementState = game.getPlacementState();
        placementState.addGamePhaseListener(this);

        getStylesheets().addAll(
                getClass().getResource("main.css").toExternalForm(),
                getClass().getResource("minions.css").toExternalForm()
        );

        boardUIState = new BoardUIState(game.getWorld());
        PlacementUIState placementUIModel = new PlacementUIState(placementState, boardUIState);
        GameUIState uiState = new GameUIState(game.getGameState(), boardUIState);
        Board board = new Board(game, boardUIState);

        minionTypeMenuPanel = new MinionTypeMenuPanel(game, placementUIModel);

        gameMenuPanel = new GameMenuPanel(game, uiState);

        ScrollPane scrollPane = new ScrollPane(board);
        setHgrow(scrollPane, Priority.ALWAYS);
        getChildren().add(scrollPane);
        setFocusTraversable(true);
    }

    /**
     * Activeert de delete-functionaliteit bij het begin van de plaatsingsfase.
     */
    @Override
    public void placementPhaseStarted() {
        getChildren().addFirst(minionTypeMenuPanel);
        setOnKeyReleased(this::deleteKeyReleased);
    }

    /**
     * Desactiveert de delete-functionaliteit na de plaatsingsfase.
     */
    @Override
    public void gamePhaseStarted() {
        getChildren().set(0, gameMenuPanel);
        setOnKeyReleased(null);
    }

    /**
     * Verwijdert de geselecteerde minions van het bord wanneer de delete-toets wordt ingedrukt.
     */
    public void deleteKeyReleased(KeyEvent event) {
        if (event.getCode() == KeyCode.DELETE) {
            event.consume();
            ObservableSet<Cell> selectedCells = boardUIState.getSelectedCells();
            for (Cell cell : selectedCells) {
                Minion minion = cell.getMinion();
                if (minion != null && placementState.getCurrentPlayer() == cell.getOwner()) { // voor alle zekerheid...
                    cell.removeMinion();
                    placementState.addToBalance(minion.getMinionType().cost());
                }
            }
            selectedCells.clear();
        }
    }

}
