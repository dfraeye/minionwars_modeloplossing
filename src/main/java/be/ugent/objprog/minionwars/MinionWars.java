package be.ugent.objprog.minionwars;

import be.ugent.objprog.minionwars.gui.MainPanel;
import be.ugent.objprog.minionwars.start.StartGameInfo;
import be.ugent.objprog.minionwars.start.StartPanel;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.jdom2.JDOMException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Hoofdprogramma. Opdrachtlijnparameters zijn:
 * <ul>
 *     <li><code>-s</code> (optioneel) Slaat fase 1 over en begint fase 2 met twee spelers 'Alice' en 'Bob' en 30 geldstukken. </li>
 *     <li>bestandsnaam (optioneel) Padnaam van het configuratiebestand. Gebruikt een standaard 'game.xml' uit het class path als
 *     deze parameter ontbreekt.</li>
 * </ul>
 */
public class MinionWars extends Application {

    private boolean skipPhase1;
    private String xmlFile;

    public MinionWars() {
        skipPhase1 = false;
        xmlFile = null;
    }

    /**
     * Verwerkt de opdrachtlijnparameters.
     */
    @Override
    public void init() {
        List<String> args = new ArrayList<>(getParameters().getRaw());
        if (!args.isEmpty() && args.getFirst().equals("-s")) {
            skipPhase1 = true;
            args.removeFirst();
        }
        if (!args.isEmpty()) {
            xmlFile = args.getFirst();
        }
    }

    @Override
    public void start(Stage stage) throws JDOMException, IOException {

        /* Fase 1 */
        StartGameInfo startGameInfo;
        if (skipPhase1) {
            startGameInfo = new StartGameInfo("Alice", "Bob", 30); // om te testen
        } else {
            StartPanel startPanel = new StartPanel();
            startPanel.showDialogAndWait();
            startGameInfo = startPanel.getGameInfo();
        }

        Game game = new Game(xmlFile, startGameInfo);

        /* Fase 2 */
        Scene scene = new Scene(new MainPanel(game));
        stage.setTitle("Minion Wars © UGent 2025");
        stage.setScene(scene);
        stage.show();

        game.start();

        /* Fase 3 wordt later gestart vanuit fase 2 */
    }

    public static void main(String[] args) {
        launch(args);
    }
}