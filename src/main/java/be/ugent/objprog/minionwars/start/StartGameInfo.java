package be.ugent.objprog.minionwars.start;

/**
 * Spelersnamen en startbalans van het spel. Resultaat van de startdialoog. Wordt doorgegeven aan
 * fase 2 en 3.
 */
public record StartGameInfo(String[] players, Integer balance) {

    public StartGameInfo(String player1, String player2, int balance) {
        this(new String[]{player1, player2}, balance);
    }
}
