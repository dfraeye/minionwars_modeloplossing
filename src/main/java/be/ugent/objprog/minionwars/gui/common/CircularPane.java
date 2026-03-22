package be.ugent.objprog.minionwars.gui.common;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

/**
 * Cirkelvormig paneel voor de weergave van bijvoorbeeld minions.
 * De achtergrondprent wordt ingesteld met behulp van CSS.
 */
public class CircularPane extends Pane {

    public CircularPane(double radius, String cssClass) {
        setPrefSize(2*radius, 2*radius);
        setClip(new Circle(radius, radius, radius));
        getStyleClass().addAll("image-pane", cssClass);
    }

    public void setCssClass(String cssClass) {
        getStyleClass().removeLast();
        getStyleClass().add(cssClass);
    }

}
