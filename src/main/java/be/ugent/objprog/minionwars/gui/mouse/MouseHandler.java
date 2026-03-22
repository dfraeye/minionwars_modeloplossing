package be.ugent.objprog.minionwars.gui.mouse;

import be.ugent.objprog.minionwars.game.Cell;

/**
 * Tegels delegeren naar een klasse die deze interface implementeert om muisgebeurtenissen op te vangen.
 */
public interface MouseHandler {

    void mouseClicked(Cell cell);
    void mouseEntered(Cell cell);
    void mouseExited();

}
