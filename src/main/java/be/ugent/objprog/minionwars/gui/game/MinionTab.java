package be.ugent.objprog.minionwars.gui.game;

import be.ugent.objprog.minionwars.game.Minion;
import be.ugent.objprog.minionwars.gui.models.MinionPickedListener;
import be.ugent.objprog.minionwars.gui.models.GameUIState;
import be.ugent.objprog.minionwars.models.GameState;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;

class MinionTab extends ActionTab implements MinionPickedListener {

    private final Button restButton;

    protected MinionTab(GameState gameState, GameUIState uiState) {
        super(gameState, uiState, "Minion");
        restButton = new Button("Rust");
        setContent(new VBox(
                new Label("Kies de overeenkomstige tab om je te verplaatsen of aan te vallen."),
                new Label("Keer naar de 'Minion'-tab terug als je in de plaats een andere minion wil selecteren."),
                new Separator(),
                new Label("Je kan ook rusten om je speciale aanval opnieuw op te laden. Je kan dan echter niet bewegen of aanvallen."),
                restButton
        ));

        gameState.actionOptions().addListener(ignored -> setDisable(gameState.actionOptions().moveOrAttackDenied()));
        restButton.setOnAction(e -> gameState.rest());
        gameState.addMinionPickedListener(this);
    }

    @Override
    protected void changeOverlays() {
        uiState.clearOverlays();
    }

    @Override
    protected void setMouseHandler() {
        uiState.setSelectMouseHandler();
    }

    @Override
    public void minionPicked(Minion minion) {
        restButton.setDisable(!minion.needsRest());
    }
}
