package be.ugent.objprog.minionwars.start;

/*
 * Getalveld met daaronder een foutmelding. Toont een fout wanneer
 * de ingegeven waarde niet binnen de opgegeven grenzen ligt (inclusief).
 */
class NumberFieldWithError extends FieldWithError{

    private final int min;
    private final int max;

    public NumberFieldWithError(String errorMessage, int min, int max) {
        super(errorMessage);
        this.min = min;
        this.max = max;
    }

    public Integer getInteger () {
        String text = textField.getText();
        try {
            if (! text.isBlank()) {
                int number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    showError(false);
                    return number;
                }
            }
        } catch (NumberFormatException e) {
            // doe niets
        }
        showError(true);
        return null;
    }
}
