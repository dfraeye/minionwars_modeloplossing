package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.models.GameState;
import be.ugent.objprog.minionwars.gui.common.MenuHeader;
import javafx.beans.Observable;

/**
 * Hoofding van het menu-paneel in de spelfase. Toont de naam van de speler, hoeveel minions deze heeft en hoeveel
 * ervan 'actief' zijn (d.w.z. nog niet hebben verplaatst of aangevallen).
 */
class GameMenuHeader extends MenuHeader {

    private final GameState gameState;

    public GameMenuHeader(GameState gameState) {
        this.gameState = gameState;
        gameState.getActiveMinions().addListener(this::adjustInfoLabel);
        gameState.addTurnListener(this);
    }

    private void adjustInfoLabel(Observable ignored) {
        infoLabel.setText(
                gameState.getActiveMinionCount() + " / " + gameState.getCurrentPlayer().getMinionCount()
        );
    }
}
