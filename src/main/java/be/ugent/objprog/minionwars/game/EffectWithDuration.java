package be.ugent.objprog.minionwars.game;

/**
 * Combineert een effect met het aantal beurten waarop dit effect nog actief blijft.
 */
public final class EffectWithDuration {

    private final Effect effect;
    private int duration;

    public EffectWithDuration(Effect effect) {
        this.effect = effect;
        this.duration = effect.getType().duration();
    }

    public Effect getEffect() {
        return effect;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

}
