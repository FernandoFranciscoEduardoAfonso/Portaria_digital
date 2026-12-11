package edu.instic.edi.view.components;

import javafx.geometry.Pos;
import javafx.scene.control.Label;

public class MeuLabel extends Label {
    public MeuLabel(String texto){
        super(texto);
        this.setMaxWidth(Double.MAX_VALUE);
        this.setAlignment(Pos.CENTER_LEFT);
        this.setStyle("-fx-font-size: 16px; -fx-translate-y: 0px;");
    }


}
