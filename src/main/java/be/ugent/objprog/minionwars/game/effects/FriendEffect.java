package be.ugent.objprog.minionwars.game.effects;

import be.ugent.objprog.minionwars.game.Effect;
import be.ugent.objprog.minionwars.game.EffectType;
import be.ugent.objprog.minionwars.game.Minion;

/**
 * Effect dat wordt toegepast op de eigen minions.
 */
abstract class FriendEffect extends Effect {

    public FriendEffect(EffectType type, int value) {
        super(type, value);
    }

    @Override
    public void attachToFriendly(Minion minion) {
        minion.effects().add(this);
    }

}
