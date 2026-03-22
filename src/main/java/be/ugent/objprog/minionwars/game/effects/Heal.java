package be.ugent.objprog.minionwars.game.effects;

import be.ugent.objprog.minionwars.game.EffectType;
import be.ugent.objprog.minionwars.game.Minion;

/**
 * Genezen verhoogt de gezondheid van een (eigen) minion.
 */
public class Heal extends FriendEffect {
    public Heal(EffectType type, int value) {
        super(type, value);
    }

    @Override
    public void apply(Minion minion) {
        minion.incrementHealth(value);
    }
}
