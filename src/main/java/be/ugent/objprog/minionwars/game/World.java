package be.ugent.objprog.minionwars.game;

import org.jdom2.Attribute;
import org.jdom2.Element;
import org.jdom2.JDOMException;

import java.util.*;

/**
 * De wereld waarop de minions zich bevinden. In essentie een lijst van cellen, maar bevat
 * ook een hulpmethode om cellen te vinden die bereikbaar zijn vanuit een bepaalde cel.
 * <p>
 * Een for each-lus over een wereld geeft al zijn cellen terug.</p>
 */
public class World implements Iterable<Cell> {

    private final List<Cell> cells;

    public World() {
        cells = new ArrayList<>();
    }

    @Override
    public Iterator<Cell> iterator() {
        return cells.iterator();
    }

    private record CellWithCost(Cell cell, int cost) {
    }

    /**
     * Alle cellen die bereikbaar zijn vanuit de gegeven cel met de gegeven verplaatsingskost.
     * De gegeven cel zelf wordt niet meegeteld.
     */
    public Set<Cell> reachableCells(Cell origin, int cost) {
        Queue<CellWithCost> queue = new LinkedList<>();
        queue.add(new CellWithCost(origin, cost));
        Set<Cell> visited = new HashSet<>();
        while (!queue.isEmpty()) {
            CellWithCost current = queue.poll();
            Cell currentCell = current.cell();
            int currentCost = current.cost();
            visited.add(currentCell);
            for (Cell neighbour: cells) {
                if (!visited.contains(neighbour) && currentCell.canMoveTo(neighbour, currentCost)) {
                    queue.add(new CellWithCost(neighbour, currentCost - neighbour.getType().getMovementCost()));
                }
            }
        }
        visited.remove(origin);
        return visited;
    }

    /**
     * Initialiseert de wereld vanuit een XML-element.
     */
    public void initFromXML(Element field, Player[] players) throws JDOMException {
        for (Element el : field.getChildren()) {
            String type = el.getName();
            if (!type.equals("void")) {
                int x = Integer.parseInt(el.getAttributeValue("x"));
                int y = Integer.parseInt(el.getAttributeValue("y"));
                CellType cellType = CellType.valueOf(type.toUpperCase());
                Attribute attribute = el.getAttribute("homebase");
                Player player = null;
                if (attribute != null) {
                    player = players[attribute.getIntValue() - 1];
                }
                cells.add(new Cell(Coordinate.of(x, y), cellType, player));
            }
        }
    }
}
