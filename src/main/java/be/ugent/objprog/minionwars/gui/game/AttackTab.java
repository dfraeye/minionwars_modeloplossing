package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.game.Cell;
import be.ugent.objprog.minionwars.game.Minion;
import be.ugent.objprog.minionwars.game.MinionType;
import be.ugent.objprog.minionwars.gui.models.MinionPickedListener;
import be.ugent.objprog.minionwars.gui.models.GameUIState;
import be.ugent.objprog.minionwars.models.GameState;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Tabblad voor het uitvoeren van een aanval. Bevat een checkbox om een speciale aanval te kiezen, een knop waarmee
 * je de minion kan genezen en een knop om de aanval te weigeren. Toont de aanvals-overlay wanneer geselecteerd.
 */
class AttackTab extends ActionTab implements MinionPickedListener {

    private final CheckBox specialAttackCheckBox;
    private final Button healButton;

    protected AttackTab(GameState gameState, GameUIState uiState) {
        super(gameState, uiState, "Val aan");
        this.healButton = new Button("Genees");
        Button declineAttackButton = new Button("Geen aanval");
        specialAttackCheckBox = new CheckBox("Gebruik speciale aanval");
        uiState.specialAttackProperty().bind(specialAttackCheckBox.selectedProperty());
        // hierdoor hoeft de mouse handler geen verwijzing te hebben naar deze tab
        setContent(
                new VBox(
                        new Label("Klik op een vijandige minion binnen het aangegeven bereik, of kies om jezelf te genezen."),
                        specialAttackCheckBox,
                        new HBox(healButton, declineAttackButton),
                        new Label("Aanvallen vanop een berg is niet mogelijk!")
                )
        );
        gameState.actionOptions().addListener(ignored -> setDisable(gameState.actionOptions().attackDenied()));

        declineAttackButton.setOnAction(e -> gameState.declineAttack());
        healButton.setOnAction(e -> gameState.heal());

        gameState.addMinionPickedListener(this);
    }

    /**
     * Toont welke cellen er vanuit de huidige cel aangevallen kunnen worden. Toont niets
     * als de huidige cel geen aanval toestaat (bijvoorbeeld een berg).
     */
    @Override
    protected void changeOverlays() {
        Cell cell = gameState.getCurrentCell();
        if (cell.getType().allowsAttack()) {
            Minion minion = cell.getMinion();
            MinionType minionType = minion.getMinionType();
            uiState.overlayCellsAtDistance(
                    cell.getPosition(),
                    minionType.minRange(),
                    minion.getMaxRange(),
                    "attack"
            );
        } else {
            uiState.clearOverlays();
        }
    }

    @Override
    protected void setMouseHandler() {
        uiState.setAttackMouseHandler();
    }

    @Override
    protected void onSelected() {
        specialAttackCheckBox.setSelected(false);
    }

    @Override
    public void minionPicked(Minion minion) {
        healButton.setDisable(!minion.canHeal());
        specialAttackCheckBox.setDisable(
                minion.getMinionType().effect() == null || minion.needsRest()
        );
    }
}
