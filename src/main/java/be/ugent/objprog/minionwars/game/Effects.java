package be.ugent.objprog.minionwars.game;

import java.util.Iterator;
import java.util.List;

/**
 * Klasse die de effecten die op een minion van toepassing zijn beheert. Afgesplitst van {@link Minion} om de
 * klasse overzichtelijker te maken.
 */
public class Effects implements Iterable<EffectWithDuration> {

    private final List<EffectWithDuration> currentEffects;
    private final Minion minion;

    public Effects(Minion minion) {
        this.minion = minion;
        this.currentEffects = new java.util.ArrayList<>();
    }

    @Override
    public Iterator<EffectWithDuration> iterator() {
        return currentEffects.iterator();
    }

    /**
     * Voeg een effect toe
     */
    public void add(Effect effect) {
        currentEffects.add(new EffectWithDuration(effect));
    }

    /**
     * Voer alle effecten uit die momenteel van toepassing zijn.
     */
    public void execute() {
        minion.reset();
        for (EffectWithDuration ed : currentEffects) {
            ed.getEffect().apply(minion);
        }
    }

    /**
     * Verminder de duur van de effecten met 1, en verwijder effecten die
     * afgelopen zijn.
     */
    public void reduce() {
        Iterator<EffectWithDuration> iterator = currentEffects.iterator();
        while (iterator.hasNext()) {
            EffectWithDuration effect = iterator.next();
            effect.setDuration(effect.getDuration() - 1);
            if (effect.getDuration() <= 0) {
                iterator.remove();
            }
        }
    }
}
