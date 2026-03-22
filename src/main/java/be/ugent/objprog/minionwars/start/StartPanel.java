package be.ugent.objprog.minionwars.start;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

/**
 * Wordt getoond als fase 1. Bevat een klein formulier dat de gebruiker moet invullen, en geeft
 * foutmeldingen bij de verschillende velden als de ingevoerde waarden niet geldig zijn.
 *
 * <p>Als volgt te gebruiken: roep eerst {@code showDialogAndWait()} op en daarna {@code getGameInfo()}
 * om de informatie op te halen die de gebruiker heeft ingegeven.
 */
public class StartPanel extends DialogPanel {

    private final TextFieldWithError textField1;
    private final TextFieldWithError textField2;
    private final NumberFieldWithError numberFieldCoins;

    public StartPanel() {
        super("Start spel");
        GridPane grid = new GridPane();
        Label label1 = new Label("Speler 1");
        Label label2 = new Label("Speler 2");
        grid.add(label1, 0, 0);
        grid.add(label2, 0, 1);
        textField1 = new TextFieldWithError("Naam is verplicht");
        textField2 = new TextFieldWithError("Naam is verplicht");
        grid.add(textField1, 1, 0);
        grid.add(textField2, 1, 1);

        Label labelCoins = new Label("Munten");
        numberFieldCoins = new NumberFieldWithError("Aantal verwacht tussen 10 en 50", 10, 50);
        grid.add(labelCoins, 0, 2);
        grid.add(numberFieldCoins, 1, 2);

        centerBox.getChildren().add(grid);
    }

    @Override
    protected void buttonPressed(ActionEvent ignored) {
        String player1 = textField1.getText();
        String player2 = textField2.getText();
        Integer coins = numberFieldCoins.getInteger();

        if (player1 != null && player2 != null && coins != null) {
            // einde fase 1
            getScene().getWindow().hide();
        }
    }

    public StartGameInfo getGameInfo() {
        return new StartGameInfo(
                new String[] {textField1.getText(), textField2.getText()},
                numberFieldCoins.getInteger()
        );
    }
}
