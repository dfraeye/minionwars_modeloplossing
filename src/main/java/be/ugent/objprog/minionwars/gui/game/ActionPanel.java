package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.gui.models.GameUIState;
import be.ugent.objprog.minionwars.models.GameState;
import javafx.beans.Observable;
import javafx.scene.control.TabPane;

/**
 * Paneel met de verschillende acties die een minion kan uitvoeren. Bestaat uit verschillende tabs
 * die al dan niet actief zijn, afhankelijk van of en welke acties de huidige minion reeds heeft uitgevoerd
 * (aanvallen, genezen, verplaasten, …)
 */
public class ActionPanel extends TabPane {

    private final ActionTab minionTab;
    private final ActionTab moveTab;
    private final ActionTab attackTab;

    public ActionPanel(GameState gameState, GameUIState uiState) {

        getStyleClass().add(STYLE_CLASS_FLOATING);

        minionTab = new MinionTab(gameState, uiState);
        moveTab = new MoveTab(gameState, uiState);
        attackTab = new AttackTab(gameState, uiState);

        getTabs().addAll(minionTab, moveTab, attackTab);
        // selecteert minionTab automatisch en installeert dus ook de juiste mouseHandler

        gameState.actionOptions().addListener(this::updateTabs);
    }

    /**
     * Selecteer de eerste tab die nog actief (enabled) is.
     */
    private void updateTabs(Observable ignored) {
        // selecteer eerste tab die enabled is
        if (! minionTab.isDisabled()) {
            getSelectionModel().select(minionTab);
        } else if (! moveTab.isDisabled()) {
            getSelectionModel().select(moveTab);
        } else {
            getSelectionModel().select(attackTab);
        }
    }

    /**
     * Installeer de correcte overlays en mouse handler. Wordt gebruikt
     * na een verwisseling van PowerPanel naar ActionPanel
     */
    public void resetUI () {
        minionTab.selectionChanged(null);
        attackTab.selectionChanged(null);
        moveTab.selectionChanged(null);
    }
}
