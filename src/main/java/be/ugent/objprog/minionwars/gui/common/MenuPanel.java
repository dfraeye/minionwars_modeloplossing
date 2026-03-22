package be.ugent.objprog.minionwars.gui.common;

import javafx.scene.layout.VBox;

/**
 * Gemeenschappelijke bovenklasse voor de twee menu-panelen: MinionTypeMenuPanel en GameMenuPanel.
 */
public class MenuPanel extends VBox {

    public MenuPanel() {
        getStyleClass().add("menu-panel");
        getStylesheets().add(MenuPanel.class.getResource("menu-panel.css").toExternalForm());
    }

}
