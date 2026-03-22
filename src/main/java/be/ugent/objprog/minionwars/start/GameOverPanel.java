package be.ugent.objprog.minionwars.start;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

import java.text.MessageFormat;

/**
 * Paneel met het 'game over'-bericht. Wordt getoond als fase 4.
 */
public class GameOverPanel extends DialogPanel {

    /**
     * @param winnerName Naam van de winnaar. Wordt in het bericht opgenomen,
     */
    public GameOverPanel(String winnerName) {
        super("Sluit af");
        Label label = new Label(
                MessageFormat.format("Game Over. {0} wint het spel!", winnerName)
        );
        centerBox.getChildren().add(label);
    }

    @Override
    protected void buttonPressed(ActionEvent ignored) {
        System.exit(0);
    }
}
