package be.ugent.objprog.minionwars.game;

import org.jdom2.Element;
import be.ugent.objprog.minionwars.game.effects.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Bevat de lijst met alle mogelijke effecten die in dit spel kunnen voorkomen.
 */
public class EffectTypeList {

    private final Map<String, EffectType> effectTypes;

    private static final Map<String, String> DESCRIPTIONS = Map.of(
            "burn", "Brandschade",
            "paralysis", "Verlamming",
            "heal", "Genezing",
            "poison", "Vergiftiging",
            "slow", "Vertraging",
            "blindness", "Blindheid",
            "rage", "Woede"
    );

    public EffectTypeList() {
        this.effectTypes = new HashMap<>();
    }

    /**
     * Initialiseert de lijst van effecttypes vanuit een XML-element.
     */
    public void initFromXML(Element effects) {
        for (Element el : effects.getChildren()) {
            String name = el.getName();
            String valueString = el.getAttributeValue("value");
            int defaultValue = valueString == null ? 0 : Integer.parseInt(valueString);
            this.effectTypes.put(name,
                    new EffectType(name, DESCRIPTIONS.get(name),
                            Integer.parseInt(el.getAttributeValue("duration")),
                            defaultValue));
        }
    }

    private Effect createEffect(EffectType effectType, int value) {
        // Deze meervoudige selectie kan vervangen worden door een map met factories
        // maar dit loont hier niet de echt de moeite
        return switch (effectType.name()) {
            case "burn" -> new Burn(effectType, value);
            case "paralysis" -> new Paralysis(effectType, value);
            case "heal" -> new Heal(effectType, value);
            case "poison" -> new Burn(effectType, value); // poison en burn hebben hetzelfde effect
            case "slow" -> new Slow(effectType, value);
            case "blindness" -> new Blindness(effectType, value);
            case "rage" -> new Rage(effectType, value);
            default -> throw new IllegalArgumentException("Onbekend effect name: " + effectType.name());
        };
    }

    /**
     * Maakt een effect aan van het gegeven type.
     * @param name Naam van het effecttype
     * @param value Overschrijf de defaultwaarde van het effecttype
     */
    public Effect createEffect(String name, int value) {
        return createEffect(effectTypes.get(name), value);
    }

    /**
     * Maakt een effect aan van het gegeven type met als waarde de defaultwaarde van het type.
     */
    public Effect createEffect(String name) {
        return createEffect(effectTypes.get(name), effectTypes.get(name).defaultValue());
    }

}
