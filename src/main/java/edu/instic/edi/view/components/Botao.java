package edu.instic.edi.view.components;

import atlantafx.base.theme.Styles;
import javafx.scene.control.Button;

public class Botao extends Button {
    //Construtor padrão: Cria um botão com o estilo azul de destaque (Accent) do AtlantaFX.
    public Botao(String texto) {
        super(texto);
        configurarEstiloBase(Styles.ACCENT); // Azul padrão do tema
    }

     //Construtor personalizado: Permite escolher o estilo (ex: Styles.DANGER para vermelho).
    public Botao(String texto, String estiloAtlanta) {
        super(texto);
        configurarEstiloBase(estiloAtlanta);
    }

    //Método privado que aplica as configurações visuais base.
    private void configurarEstiloBase(String estilo) {
        this.getStyleClass().add(estilo);
        this.setMaxWidth(Double.MAX_VALUE); // Faz o botão ocupar a largura toda do contentor
        this.setPrefHeight(40); // Altura padrão confortável para clicar
        this.setStyle("-fx-background-radius: 8px;");
    }
}