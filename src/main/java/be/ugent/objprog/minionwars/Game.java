package be.ugent.objprog.minionwars;

import be.ugent.objprog.minionwars.game.*;
import be.ugent.objprog.minionwars.start.StartGameInfo;
import be.ugent.objprog.minionwars.models.GamePhaseModel;
import be.ugent.objprog.minionwars.models.GameState;
import be.ugent.objprog.minionwars.models.PlacementState;
import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;

import java.io.File;
import java.io.IOException;

/**
 * Overkoepelend object dat alle informatie over het spel bevat.
 * Verwerkt het configuratiebestand bij het aanmaken.
 */
public class Game {

    private final World world;
    private final MinionTypeList minionTypeList;
    private final PowerList powerList;

    private final GamePhaseModel gamePhaseModel;
    private final PlacementState placementState;
    private final GameState gameState;

    public Game(String xmlFile, StartGameInfo info) throws IOException, JDOMException {
        this.world = new World();
        this.minionTypeList = new MinionTypeList();
        this.powerList = new PowerList();

        Player[] players = new Player[]{
                new Player(info.players()[0]),
                new Player(info.players()[1]),
        };

        this.gamePhaseModel = new GamePhaseModel();
        this.placementState = new PlacementState(players, info.balance(), gamePhaseModel);
        this.gameState = new GameState(world, players, gamePhaseModel);
        initFromXML(xmlFile, players);
    }

    private void initFromXML(String xmlFile, Player[] players) throws JDOMException, IOException {
        Document document;
        if (xmlFile == null) {
            // game.xml in class path
            document = new SAXBuilder().build(MinionWars.class.getResourceAsStream("game.xml"));
        } else {
            // bestandsnaam op opdrachtlijn
            document = new SAXBuilder().build(new File(xmlFile));
        }

        Element rootElement = document.getRootElement();

        world.initFromXML(rootElement.getChild("field"), players);
        EffectTypeList effectTypeList = new EffectTypeList();
        effectTypeList.initFromXML(rootElement.getChild("effects"));
        minionTypeList.initFromXML(rootElement.getChild("minions"), effectTypeList);
        powerList.initFromXML(rootElement.getChild("powers"), effectTypeList);
    }

    public MinionTypeList getMinionTypeList() {
        return minionTypeList;
    }

    public PowerList getPowerList() {
        return powerList;
    }

    public World getWorld() {
        return world;
    }

    public GameState getGameState() {
        return gameState;
    }

    public PlacementState getPlacementState() {
        return placementState;
    }

    /**
     * Start de plaatsingsfase.
     */
    public void start() {
        gamePhaseModel.startPlacementPhase();
    }
}
