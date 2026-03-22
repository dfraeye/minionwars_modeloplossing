package be.ugent.objprog.minionwars.game;

import org.jdom2.Element;

import java.util.*;

/**
 * De lijst van alle krachten voor dit spel. Een for each-lus over dit object
 * geeft alle krachten terug in deze lijst.
 */
public class PowerList implements Iterable<Power> {

    private final List<Power> allPowers;

    @Override
    public Iterator<Power> iterator() {
        return allPowers.iterator();
    }

    private static final Map<String, String> DESCRIPTIONS = Map.of(
            "fireball", "Vuurbal",
            "lightning", "Bliksem",
            "heal", "Genezing"
    );

    public PowerList() {
        this.allPowers = new ArrayList<>();
    }

    /**
     * Initialiseert de lijst van minion types vanuit een XML-element.
     */
    public void initFromXML(Element powers, EffectTypeList effectTypeList) {
        for (Element el : powers.getChildren()) {
            String name = el.getName();
            String description = DESCRIPTIONS.get(name);
            Effect effect = null; // geen effect, per default
            String effectName = el.getAttributeValue("effect");
            if (effectName != null) {
                String effectValueString = el.getAttributeValue("effect-value");
                effect = effectValueString == null ?
                        effectTypeList.createEffect(effectName) :
                        effectTypeList.createEffect(effectName, Integer.parseInt(effectValueString));
            }
            allPowers.add(new Power(name,
                    description,
                    Integer.parseInt(el.getAttributeValue("radius")),
                    Integer.parseInt(el.getAttributeValue("value")),
                    effect));
        }
    }
}
