package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.gui.models.GameUIState;
import be.ugent.objprog.minionwars.models.GameState;
import javafx.event.Event;
import javafx.scene.control.Tab;

/**
 * Gemeenschappelijke bovenklasse van de verschillende tabs binnen het ActionPanel. Implementaties
 * overschrijven de methoden die mouse handlers installeren en de overlays aanpassen wanneer deze tab geselecteerd wordt.
 */
abstract class ActionTab extends Tab {

    protected final GameUIState uiState;
    protected final GameState gameState;

    protected ActionTab(GameState gameState, GameUIState uiState, String title) {
        super(title);
        this.gameState = gameState;
        this.uiState = uiState;
        setClosable(false);
        setOnSelectionChanged(this::selectionChanged);
    }

    public void selectionChanged(Event ignored) {
        if (isSelected()) {
            setMouseHandler();
            changeOverlays();
            onSelected();
        }
    }

    /**
     * Pas de overlays aan wanneer deze tab geselecteerd wordt.
     */
    protected abstract void changeOverlays();

    /**
     * Installeer de gepaste mouse handler voor deze tab
     */
    protected abstract void setMouseHandler();

    /**
     * Bijkomende acties die moeten gebeuren wanneer deze tab geselecteerd wordt.
     */
    protected void onSelected() {
        // deze implementatie is leeg
    }

}
