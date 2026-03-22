package be.ugent.objprog.minionwars.game;

/**
 * Beschrijft één van de speciale krachten die kunnen uitgevoerd worden.
 */
public record Power(String name, String description, int radius, int value, Effect effect) {

    // We hadden hier ook overerving kunnen gebruiken om het verschil te maken tussen genezende en
    // aanvallende krachten, maar dat leek wat te veel moeite

    public void apply(Minion minion, Player currentPlayer) {
        boolean isHeal = "heal".equals(name);
        if (minion.getOwner() == currentPlayer) {
            // eigen minion
            if (isHeal) {
                minion.incrementHealth(value);
            }
            if (effect != null) {
                effect.attachToFriendly(minion);
            }
        } else {
            // vijandige minion
            if (! isHeal) {
                minion.incrementHealth(-value);
            }
            if (effect != null) {
                effect.attachToEnemy(minion);
            }
        }
    }

}
