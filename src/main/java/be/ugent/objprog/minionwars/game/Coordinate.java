package be.ugent.objprog.minionwars.game;

/**
 * 'Cubische' coördinaten van een tegel. De som van de drie coördinaten is steeds 0.
 * Twee tegels zijn buur als ze in elke coördinaat hoogstens 1 verschillen (en niet dezelfde tegel zijn).
 * @see <a href="https://www.redblobgames.com/grids/hexagons-v1/#coordinates-cube">Hexagonal Grids - Red Blob Games</a>
 */
public record Coordinate(int q, int r, int s) {

    /**
     * Zet x,y-coördinaten uit de opgave om naar dit soort cubische coördinaten.
     */
    public static Coordinate of(int x, int y) {
        int xx = 2 * x + y % 2;
        return new Coordinate((-xx - y) / 2, (xx - y) / 2, y);
    }

    /**
     * X-coordinaat van de tegel. Gecorrigeerd met ½ afhankelijk van de rij waarin de tegel ligt.
     */
    public double correctedX() {
        return 0.5*(r - q);
    }

    /**
     * Corresponderende Y-coördinaat voor deze tegel.
     */
    public double y() {
        return s;
    }

    /**
     * Afstand in vogelvlucht (geteld in aantal tegels). Gebruikt bij aanvallen.
     */
    public int distance(Coordinate other) {
        return Math.max(
                Math.max(Math.abs(other.q - this.q), Math.abs(other.r - this.r)),
                Math.abs(other.s - this.s)
        );
    }

}
