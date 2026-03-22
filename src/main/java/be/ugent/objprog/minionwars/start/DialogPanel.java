package be.ugent.objprog.minionwars.start;

import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * Gemeenschappelijke bovenklasse voor het paneel in zowel de start-dialoog als de game-over-dialoog.
 * Bevat een centraal paneel, dat door de onderklasse moet worden ingevuld en een knop onderaan waarvan
 * de actie in de onderklasse wordt gedefinieerd.
 */
abstract class DialogPanel extends BorderPane {

    protected final HBox centerBox;

    public DialogPanel(String buttonCaption) {

        getStylesheets().add(
                getClass().getResource("start.css").toExternalForm()
        );

        getStyleClass().add("dialog-panel");

        HBox bottomBox = new HBox();
        bottomBox.getStyleClass().add("bottom-box");
        Button button = new Button(buttonCaption);
        button.setOnAction(this::buttonPressed);
        button.setDefaultButton(true);
        bottomBox.getChildren().add(button);
        setBottom(bottomBox);

        centerBox = new HBox();
        centerBox.getStyleClass().add("center-box");
        setCenter(centerBox);

        // center box moet verder worden aangevuld door de kinderen

    }

    protected abstract void buttonPressed(ActionEvent ignored);

    /**
     * Toon deze dialoog en wacht tot er op de knop gedrukt wordt.
     */
    public void showDialogAndWait() {
        Stage dialog = new Stage (StageStyle.UNDECORATED);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setScene(new Scene(this));
        dialog.setTitle("Minion Wars © UGent 2025");
        dialog.setResizable(false);
        dialog.showAndWait();
    }
}
