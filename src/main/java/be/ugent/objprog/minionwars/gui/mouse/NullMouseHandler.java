package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.Cell;

/**
 * {@link MouseHandler} zonder effect. Wordt gebruikt wanneer het krachten-menu open is,
 * maar er nog geen kracht is geselecteerd en voor het aanvals-menu wanneer
 * een aanval niet mogelijk is (bijv. omdat die vanop een berg zou gebeuren)
 */
public class NullMouseHandler implements MouseHandler {
    @Override
    public void mouseClicked(Cell ignored) {
        // do nothing
    }

    @Override
    public void mouseEntered(Cell ignored) {
        // do nothing
    }

    @Override
    public void mouseExited() {
        // do nothing
    }
}
