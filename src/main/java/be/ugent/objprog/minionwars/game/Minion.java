package be.ugent.objprog.minionwars.game;

/**
 * Een minion die zich op het bord (de wereld) bevindt. Slaat eigenschappen op van die minion en biedt
 * heel wat mogelijkheden om die eigenschappen aan te passen. Een deel van die mogelijkheden zijn afgesplitst
 * in de klasse {@link Effects}, die via de methode 'effects()' kan worden benaderd.
 * <p>Zie getters voor de betekenissen van die eigenschappen. Merk op dat er naar geen enkele eigenschap
 * direct kan 'geluisterd' worden.</p>
 */
public class Minion {
    private final MinionType minionType;
    private final Player owner;
    private int health; // levenspunten van de minion
    private int timesHealed;
    private boolean paralysed;
    private int attack;
    private int maxRange;
    private int movement;
    private int needsRest;

    private final Effects effects;

    public Minion(MinionType minionType, Player owner) {
        this.minionType = minionType;
        this.owner = owner;
        this.health = minionType.defence();
        this.timesHealed = 0;
        this.effects = new Effects(this);
        reset();
    }

    /* EIGENSCHAPPEN
       ============= */

    /**
     * Het minion-type voor deze minion.
     */
    public MinionType getMinionType() {
        return minionType;
    }

    /**
     * De speler die deze minion bezit.
     */
    public Player getOwner() {
        return owner;
    }

    /**
     * Aanvalspunten van deze minion. Wordt afgetrokken van de gezondheidspunten van de
     * tegenstander bij een aanval.
     */
    public int getAttack() {
        return attack;
    }

    /**
     * Verhoog de aanvalspunten. Kan het gevolg zijn van een effect.
     */
    public void incrementAttack(int value) {
        attack += value;
    }

    /**
     * String die de huidige gezondheid van de minion weergeeft en de maximale
     * gezondheid die voor dit type mogelijk is. (Gezondheid = levenspunten = verdedigingspunten)
     */
    public String getHealthString() {
        return health + "/" + minionType.defence();
    }

    /**
     * Is de gezondheid van deze minion niet meer hoog genoeg?
     */
    public boolean isDead() {
        return health <= 0;
    }

    /**
     * Verhoog de gezondheid met de gegeven (positieve of negatieve) waarde.
     * De gezondheid kan nooit hoger worden dan het maximum voor dit type.
     */
    public void incrementHealth(int value) {
        health = Math.min(health + value, minionType.defence());
    }

    /**
     * De maximale afstand voor een aanval. Kan afwijken van de defaultwaarde als gevolg
     * van een effect.
     */
    public int getMaxRange() {
        return maxRange;
    }

    /**
     * Verminder de maximale afstand voor een aanval als gevolg van een effect.
     */
    public void decrementMaxRange(int value) {
        maxRange -= value;
    }

    /**
     * De maximale verplaatsingsafstand. Kan afwijken van de defaultwaarde als gevolg
     * van een effect.
     */
    public int getMovement() {
        return movement;
    }

    /**
     * Verminder de maximale verplaatsingsafstand als gevolg van een effect.
     */
    public void decrementMovement(int value) {
        movement -= value;
    }

    /**
     * Kan de minion zichzelf nog genezen? (Maximaal 2 keer)
     */
    public boolean canHeal() {
        return timesHealed < 2;
    }

    /**
     * Genees deze minion. Dit kan maximaal 2 keer.
     */
    public void heal() {
        if (canHeal()) {
            timesHealed++;
            incrementHealth(2);
        }
    }

    /**
     * Verminder de gezondheid van deze minion als gevolg van een aanval van een andere minion.
     */
    public void attackedBy(Minion other) {
        health -= other.attack;
    }

    /**
     * Kan de minion zijn speciale aanval gebruiken, of moet hij eerst nog rusten?
     */
    public boolean needsRest() {
        return needsRest > 0;
    }

    /**
     * Stel in dat de minion twee keer moet rusten vooraleer hij zijn speciale aanval kan gebruiken.
     */
    public void setNeedsRest() {
        this.needsRest = 2;
    }

    /**
     * Rust om de speciale aanval terug op te laden.
     */
    public void rest() {
        if (needsRest > 0) {
            needsRest--;
        }
    }


    /**
     * Is deze minion verlamd? Dit kan het gevolg zijn van een effect.
     */
    public boolean isParalysed() {
        return paralysed;
    }

    /**
     * Verlam deze minion.
     */
    public void paralyse() {
        this.paralysed = true;
    }

    /**
     * Biedt toegang tot de effecten die op deze minion van toepassing zijn.
     */
    public Effects effects() {
        return effects;
    }

    // gebruikt vanuit Effects. Maakt alle effecten ongedaan, behalve die op de gezondheid
    void reset() {
        this.paralysed = false;
        this.attack = minionType.attack();
        this.maxRange = minionType.maxRange();
        this.movement = minionType.movement();
    }
}
