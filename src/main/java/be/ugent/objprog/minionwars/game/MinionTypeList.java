package be.ugent.objprog.minionwars.game;

import org.jdom2.Element;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Bevat de lijst met alle mogelijke miniontypes die in dit spel kunnen voorkomen.
 * Een for each-lus over dit object geeft alle types terug uit deze lijst.
 */
public class MinionTypeList implements Iterable<MinionType> {

    private final List<MinionType> allMinionTypes;

    public MinionTypeList() {
        this.allMinionTypes = new ArrayList<>();
    }

    @Override
    public Iterator<MinionType> iterator() {
        return allMinionTypes.iterator();
    }

    /**
     * Initialiseert de lijst van minion types vanuit een XML-element.
     */
    public void initFromXML(Element minions, EffectTypeList effectTypeList) {
        for (Element el : minions.getChildren()) {
            String[] rangeParts = el.getAttributeValue("range").split("\\s+"); // range is een string van de vorm "min max"
            Effect effect = null;
            String effectName = el.getAttributeValue("effect");
            if (effectName != null) {
                String effectValueString = el.getAttributeValue("effect-value");
                if (effectValueString != null) {
                    effect = effectTypeList.createEffect(effectName, Integer.parseInt(effectValueString));
                } else {
                    effect = effectTypeList.createEffect(effectName);
                }
            }
            allMinionTypes.add(new MinionType(
                    "minion-" + el.getName(),
                    el.getAttributeValue("name"),
                    Integer.parseInt(el.getAttributeValue("cost")),
                    Integer.parseInt(el.getAttributeValue("attack")),
                    Integer.parseInt(el.getAttributeValue("defence")),
                    Integer.parseInt(el.getAttributeValue("movement")),
                    Integer.parseInt(rangeParts[0]),
                    Integer.parseInt(rangeParts[1]),
                    effect
            ));
        }
    }

}
