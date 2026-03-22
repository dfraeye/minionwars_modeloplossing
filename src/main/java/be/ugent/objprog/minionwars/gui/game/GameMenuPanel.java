package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.Game;
import be.ugent.objprog.minionwars.gui.models.GameUIState;
import be.ugent.objprog.minionwars.models.GamePhaseListener;
import be.ugent.objprog.minionwars.models.GameState;
import be.ugent.objprog.minionwars.gui.common.MenuPanel;
import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Menupaneel voor de spelfase.
 */
public class GameMenuPanel extends MenuPanel implements GamePhaseListener {

    private final GameUIState uiState;
    private final StandardGamePanel standardGamePanel;
    private final PowerListPanel powerGamePanel;
    private final ToggleButton powerButton;

    public GameMenuPanel(Game game, GameUIState uiState) {

        GameState gameState = game.getGameState();
        gameState.addGamePhaseListener(this);

        GameMenuHeader gameMenuHeader = new GameMenuHeader(gameState);

        Button button = new Button("Einde beurt");
        button.setOnAction(event -> gameState.nextPlayer());
        button.disableProperty().bind(Bindings.isNotEmpty(gameState.getActiveMinions()));

        standardGamePanel = new StandardGamePanel(gameState, uiState);
        powerGamePanel = new PowerListPanel(game, uiState);
        powerButton = new ToggleButton("Kracht");
        powerButton.selectedProperty().addListener(this::powerButtonToggled);
        powerButtonToggled(null); // enkel standardGamePanel zichtbaar

        StackPane centralPane = new StackPane (standardGamePanel, powerGamePanel);
        VBox.setVgrow(centralPane, Priority.ALWAYS);

        getChildren().setAll(
                gameMenuHeader,
                centralPane,
                new HBox(powerButton, button)  // button moet horizontaal gecentreerd worden
        );

        this.uiState = uiState;
    }

    private void powerButtonToggled(Observable ignored) {
        boolean isPowerSelected = powerButton.isSelected();
        powerGamePanel.setVisible(isPowerSelected);
        standardGamePanel.setVisible(!isPowerSelected);
        // stel mouse handler in en overlays
        if (isPowerSelected) {
            powerGamePanel.resetUI();
        } else {
            standardGamePanel.resetUI();
        }
    }

    @Override
    public void placementPhaseStarted() {
        // leeg - dit paneel wordt nog niet getoond in deze fase
    }

    @Override
    public void gamePhaseStarted() {
        uiState.setSelectMouseHandler();
        uiState.clearAll();
    }
}
