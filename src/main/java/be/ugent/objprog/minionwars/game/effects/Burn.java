package be.ugent.objprog.minionwars.game.effects;

import be.ugent.objprog.minionwars.game.EffectType;
import be.ugent.objprog.minionwars.game.Minion;

/**
 * Branden (of vergif) vermindert de gezondheid van een minion.
 */
public class Burn extends EnemyEffect {

    public Burn(EffectType type, int value) {
        super(type, value);
    }

    @Override
    public void apply(Minion minion) {
        minion.incrementHealth (- value);
    }
}
