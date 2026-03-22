package be.ugent.objprog.minionwars.gui.board;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.Game;
import be.ugent.objprog.minionwars.game.Player;
import be.ugent.objprog.minionwars.models.TurnListener;
import be.ugent.objprog.minionwars.gui.models.BoardUIState;
import javafx.scene.Node;

/**
 * Spelbord met tegels.
 * <p>De layout van de tegels werd afgesplitst in de bovenklasse {@link BoardLayout}.</p>
 */
public class Board extends BoardLayout {

    private final BoardUIState boardUIState;

    public Board(Game game, BoardUIState boardUIState) {
        this.getStylesheets().add(getClass().getResource("board.css").toExternalForm());

        this.boardUIState = boardUIState;

        for (Cell cell : game.getWorld()) {
            getChildren().add(new HexTile(cell, boardUIState));
        }

        // Bij het begin van elke beurt worden o.a. highlights gewist en overlays aangepast.
        game.getPlacementState().addTurnListener(new PlacementTurnListener());
        game.getGameState().addTurnListener(new GameTurnListener());
    }

    public class PlacementTurnListener implements TurnListener {
        @Override
        public void turnStarted(Player player, Player ignored) {
            for (Node node : getChildren()) {
                HexTile tile = (HexTile) node; // cast is hier moeilijk te vermijden
                tile.resetFully();
            }
            boardUIState.overlayCellsOwnedBy(player);
        }
    }

    public class GameTurnListener implements TurnListener {
        @Override
        public void turnStarted(Player player, Player ignored) {
            for (Node node : getChildren()) {
                HexTile tile = (HexTile) node; // cast is hier moeilijk te vermijden
                tile.reset(player);
            }
        }
    }
}
