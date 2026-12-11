package edu.instic.edi.view.Layouts;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class AdminLayout extends VBox {

    public AdminLayout() {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);

        Label titulo = new Label("Painel do Administrador");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        // Aqui vais adicionar as tabelas e botões do Admin no futuro

        this.getChildren().add(titulo);
    }
}