package be.ugent.objprog.minionwars.start;

/**
 * Tekstveld met daaronder een foutmelding.
 */
class TextFieldWithError extends FieldWithError{

    public TextFieldWithError(String errorMessage) {
        super(errorMessage);
    }

    public String getText () {
        String text = textField.getText();
        if (text.isBlank()) {
            showError(true);
            return null;
        } else {
            showError(false);
            return text;
        }
    }
}
