package be.ugent.objprog.minionwars.start;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * Basisklasse voor tekstvelden met daaronder een foutmelding.
 * @see TextFieldWithError
 * @see NumberFieldWithError
 */
abstract class FieldWithError extends VBox {

    private final Label errorLabel;
    protected final TextField textField;

    protected FieldWithError(String errorMessage) {
        this.errorLabel = new Label(errorMessage);
        this.textField = new TextField();
        getChildren().addAll(textField, errorLabel);
        setFillWidth(false);
        getStyleClass().add("field-with-error");
        errorLabel.setVisible(false);
        textField.textProperty().addListener(ignored -> showError(false));
    }

    /**
     * Toon het foutbericht onder het tekstveld, of niet, afhankelijk van de parameter.
     */
    protected void showError(boolean valid) {
        if (valid) {
            getStyleClass().add("error");
            errorLabel.setVisible(true);
        } else {
            getStyleClass().removeAll("error");
            errorLabel.setVisible(false);
        }
    }
}
