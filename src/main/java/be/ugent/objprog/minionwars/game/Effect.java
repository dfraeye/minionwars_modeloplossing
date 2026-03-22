package be.ugent.objprog.minionwars.game;

/**
 * Een effect dat kan worden toegepast op een minion. Onderklassen dienen één van de
 * methoden {@link #attachToFriendly(Minion)} of {@link #attachToEnemy(Minion)} te implementeren afhankelijk
 * van of ze bedoeld zijn voor de eigen minions of de vijandige minions.
 * <p>Concrete implementaties van deze klasse bevinden zich in het pakket {@code effects}</p>
 */
public abstract class Effect {

    private final EffectType type;
    protected final int value;

    public Effect(EffectType type, int value) {
        this.type = type;
        this.value = value;
    }

    public EffectType getType() {
        return type;
    }

    public void attachToFriendly(Minion minion) {
        // deze implementatie doet niets
    }

    public void attachToEnemy(Minion minion) {
        // deze implementatie doet niets
    }

    /**
     * Voer het effect uit op een minion
     */
    public abstract void apply(Minion minion);
}
