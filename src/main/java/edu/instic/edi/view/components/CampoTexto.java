package edu.instic.edi.view.components;

import atlantafx.base.theme.Styles;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CampoTexto extends TextField {

    public CampoTexto(String placeholder) {
        super();
        this.setPromptText(placeholder);
        this.getStyleClass().add(Styles.TEXT_NORMAL); // Estilo de texto do AtlantaFX
        this.setPrefHeight(35);
        this.setMaxWidth(Double.MAX_VALUE);
        this.setStyle("-fx-background-radius: 8px;");
    }
}