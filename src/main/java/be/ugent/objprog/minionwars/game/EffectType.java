package be.ugent.objprog.minionwars.game;

/**
 * Beschrijf een effecttype, t.t.z., de vaste gegevens die bij een effect horen. Merk op dat
 * een effect (enkel) de defaultwaarde van zijn type kan overschrijven.
 */
public record EffectType(String name, String description, int duration, int defaultValue) {

}
