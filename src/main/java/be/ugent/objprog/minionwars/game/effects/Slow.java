package be.ugent.objprog.minionwars.game.effects;

import be.ugent.objprog.minionwars.game.EffectType;
import be.ugent.objprog.minionwars.game.Minion;

/**
 * Vertraging vermindert de verplaatsingspunten van een minion.
 */
public class Slow extends EnemyEffect {

    public Slow(EffectType type, int value) {
        super(type, value);
    }

    @Override
    public void apply(Minion minion) {
        minion.decrementMovement(value);
    }
}
