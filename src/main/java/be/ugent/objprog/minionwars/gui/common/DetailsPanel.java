package be.ugent.objprog.minionwars.gui.common;

import javafx.beans.Observable;
import javafx.beans.property.ObjectProperty;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

/**
 * Gemeenschappelijke bovenklasse van MinionTypePanel en PowerPanel. Toont één enkel item in een lijst. Klikken
 * kan dit element selecteren of deselecteren. Luistert naar
 * een JavaFX-eigenschap die telkens aangeeft welk item geselecteerd is. Selectie wordt visueel weergegeven
 * via CSS.
 */
public class DetailsPanel<T> extends HBox {

    protected final T item;
    private final ObjectProperty<T> selectedItem;

    public DetailsPanel(T item, ObjectProperty<T> selectedItem) {
        this.item = item;
        this.selectedItem = selectedItem;
        selectedItem.addListener(this::itemSelected);
        setOnMouseClicked(this::mouseClicked);
        getStyleClass().add("details-panel");
        getStylesheets().add(DetailsPanel.class.getResource("details-panel.css").toExternalForm());
    }

    private void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.isControlDown()) {
            selectedItem.set(null);
        } else {
            selectedItem.set(item);
        }
    }

    private void itemSelected(Observable ignored) {
        if (selectedItem.get() == item) {
            getStyleClass().add("selected");
        } else {
            getStyleClass().removeAll("selected");
        }
    }

}
