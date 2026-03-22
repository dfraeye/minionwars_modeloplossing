package be.ugent.objprog.minionwars.game.effects;

import be.ugent.objprog.minionwars.game.EffectType;
import be.ugent.objprog.minionwars.game.Minion;

/**
 * Woede verhoogt de aanvalskracht van een (eigen) minion.
 */
public class Rage extends FriendEffect {

    public Rage(EffectType type, int value) {
        super(type, value);
    }

    @Override
    public void apply(Minion minion) {
        minion.incrementAttack(value);
    }
}
