package be.ugent.objprog.minionwars.game.effects;

import be.ugent.objprog.minionwars.game.EffectType;
import be.ugent.objprog.minionwars.game.Minion;

/**
 * Verlamming zorgt dat een minion een aantal beurten niet actief kan zijn.
 */
public class Paralysis extends EnemyEffect {

    public Paralysis(EffectType type, int value) {
        super(type, value);
    }

    @Override
    public void apply(Minion minion) {
        minion.paralyse();
    }
}
