package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.game.EffectWithDuration;
import be.ugent.objprog.minionwars.game.Minion;
import be.ugent.objprog.minionwars.gui.models.GameUIState;
import be.ugent.objprog.minionwars.gui.models.MinionPickedListener;
import be.ugent.objprog.minionwars.models.GameState;
import javafx.beans.Observable;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Paneel dat standaard getoond wordt in het menupaneel, tussen hoofding en knoppen.
 * (Het alternatief is een {@link PowerListPanel}.) De inhoud van dit paneel varieert naargelang
 * welke cel er is geselecteerd: geen cel, een lege cel, een cel met een vijandige minion, een cel
 * met een eigen minion die niet actief is, of een cel met een eigen actieve minion.
 */
class StandardGamePanel extends StackPane implements MinionPickedListener {

    private final TerrainPanel terrainPanel;
    private final MinionPanel minionPanel;
    private final VBox effectPanel;
    private final ActionPanel actionPanel;

    private final GameUIState uiState;
    private final GameState gameState;

    public StandardGamePanel(GameState gameState, GameUIState uiState) {
        this.uiState = uiState;
        this.gameState = gameState;

        // Drie kinderen: place holder, cell panel en minion panel
        terrainPanel = new TerrainPanel();
        minionPanel = new MinionPanel();

        effectPanel = new VBox();
        effectPanel.getStyleClass().add("effects");

        actionPanel = new ActionPanel(gameState, uiState);
        VBox.setVgrow(actionPanel, Priority.ALWAYS);

        getChildren().addAll(
                new Label("(selecteer een cel)"),
                new VBox(terrainPanel), // in VBox om niet het ganse stackpane in beslag te nemen
                new VBox(minionPanel, effectPanel, actionPanel)
        );

        uiState.getSelectedCells().addListener(this::selectionChanged);
        gameState.addMinionPickedListener(this);
        selectionChanged(null); // toont de place holder
    }

    private void selectionChanged(Observable ignored) {
        // verberg all kinderen van het stack pane
        ObservableList<Node> children = getChildren();
        for (Node child : children) {
            child.setVisible(false);
        }

        Cell cell = uiState.getSelectedCell();
        if (cell == null) {
            children.getFirst().setVisible(true);
        } else {
            Minion minion = cell.getMinion();
            if (minion == null) {
                terrainPanel.setCell(cell);
                children.get(1).setVisible(true);
            } else {
                minionPanel.setCell(cell);
                children.get(2).setVisible(true);
                actionPanel.setVisible(gameState.isActiveMinion(minion));
                // status en effects worden achteraf ingevuld wanneer MinionPickedListener wordt geactiveerd
            }
        }
    }

    @Override
    public void minionPicked(Minion minion) {
        minionPanel.setMinionStatus(minion);
        setEffects(minion);
    }

    private void setEffects(Minion minion) {
        effectPanel.getChildren().clear();
        for (EffectWithDuration effect : minion.effects()) {
            effectPanel.getChildren().add(new EffectLine(effect));
        }
    }

    /**
     * Stel overlays en mouse handler opnieuw in wanneer dit paneel zichtbaar wordt,
     * nadat het krachten-menu wordt gesloten.
     */
   public void resetUI () {
        actionPanel.resetUI();
    }


}
