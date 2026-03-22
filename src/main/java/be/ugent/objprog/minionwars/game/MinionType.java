package be.ugent.objprog.minionwars.game;

/**
 * Informatie over een bepaald <i>type</i> van minion.
 * <p>
 * Beschrijft (vaste) eigenschappen van een minion. Voor defence is dit de maximale waarde,
 * voor attack, movement, maxRange is dit de default waarde.
 */
public record MinionType(
        String cssName,  // "minion-" + XML-naam
        String name,     // Nederlandse benaming
        int cost,        // kostprijs in coins
        int attack,      // aanvalskracht
        int defence,     // aantal levenspunten = verdedigingspunten = gezondheid
        int movement,    // aantal stappen dat de minion kan zetten
        int minRange,
        int maxRange,    // bereik bij aanvallen
        Effect effect    // eventueel effect bij speciale aanval
) {
}
