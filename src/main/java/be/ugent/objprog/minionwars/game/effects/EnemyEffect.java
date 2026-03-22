package be.ugent.objprog.minionwars.game.effects;

import be.ugent.objprog.minionwars.game.Effect;
import be.ugent.objprog.minionwars.game.EffectType;
import be.ugent.objprog.minionwars.game.Minion;

/**
 * Effect dat wordt toegepast op de minions van de andere speler.
 */
abstract class EnemyEffect extends Effect {

    public EnemyEffect(EffectType type, int value) {
        super(type, value);
    }

    @Override
    public void attachToEnemy(Minion minion) {
        minion.effects().add(this);
    }
}
