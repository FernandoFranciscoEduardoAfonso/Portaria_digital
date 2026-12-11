package edu.instic.edi.view.components;

import atlantafx.base.theme.Dracula;
import atlantafx.base.theme.PrimerLight;
import atlantafx.base.theme.Styles;
import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;

public class BotaoTema extends Button {
    private boolean isModoEscuro = false;

    public BotaoTema() {
        super("Claro");

        // Estilização
        this.getStyleClass().addAll(Styles.ACCENT);
        this.setPrefSize(90, 30);
//        this.setTextFill(Color.WHITE);
        this.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-border: none; -fx-background-radius: 60px; -fx-border-radius: 60px; -fx-cursor: hand;");

        this.setOnAction(e -> alternarTema());
    }

    private void alternarTema() {
        if (isModoEscuro) {
            // Mudar para Claro
            Application.setUserAgentStylesheet(new PrimerLight().getUserAgentStylesheet());
            this.setText("Claro");
            isModoEscuro = false;
        } else {
            // Mudar para Escuro
            Application.setUserAgentStylesheet(new Dracula().getUserAgentStylesheet());
            this.setText("Escuro");
            isModoEscuro = true;
        }
    }
}