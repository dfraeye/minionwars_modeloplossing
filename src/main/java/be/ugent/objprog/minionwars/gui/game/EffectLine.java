package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.game.EffectWithDuration;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

import java.text.MessageFormat;

/**
 * Toont informatie over een effect dat bij een minion actief is: welk effect en hoe lang het nog duurt.
 */
class EffectLine extends HBox {

    public EffectLine(EffectWithDuration ed) {
        Label rightLabel = new Label(
                MessageFormat.format(
                        "nog {0,choice,1#1 beurt|1<{0,number,integer} beurten}",
                        ed.getDuration()
                ));
        rightLabel.getStyleClass().add("right-label");
        HBox.setHgrow(rightLabel, Priority.ALWAYS);
        getChildren().addAll(
                new Label(ed.getEffect().getType().description()),
                rightLabel
        );
    }
}
