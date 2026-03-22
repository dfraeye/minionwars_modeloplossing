package be.ugent.objprog.minionwars.game.effects;

import be.ugent.objprog.minionwars.game.EffectType;
import be.ugent.objprog.minionwars.game.Minion;

/**
 * Blindheid vermindert de aanvalsradius van een minion.
 */
public class Blindness extends EnemyEffect {

    public Blindness(EffectType type, int value) {
        super(type, value);
    }

    @Override
    public void apply(Minion minion) {
        minion.decrementMaxRange(value);
    }
}
