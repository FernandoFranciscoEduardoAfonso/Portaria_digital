package edu.instic.edi.view.components;

import atlantafx.base.theme.Styles;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;


public class Alerta {
    public static void alerta(Alert.AlertType tipo, String titulo, String mensagem) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null); // Remove o cabeçalho para ficar mais limpo
        alerta.setContentText(mensagem);

        // Aplica a fonte e o estilo do AtlantaFX
        alerta.getDialogPane().getStyleClass().add(Styles.TEXT_NORMAL);

        // Estiliza o botão OK do alerta
        alerta.getDialogPane().lookupButton(ButtonType.OK).getStyleClass().add(Styles.ACCENT);
        alerta.showAndWait();
    }

    public static void sucesso(String titulo, String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null); // Remove o cabeçalho para ficar mais limpo
        alerta.setContentText(mensagem);

        // Aplica a fonte e o estilo do AtlantaFX
        alerta.getDialogPane().getStyleClass().add(Styles.TEXT_NORMAL);

        // Estiliza o botão OK do alerta
        alerta.getDialogPane().lookupButton(ButtonType.OK).getStyleClass().add(Styles.ACCENT);
        alerta.showAndWait();
    }

}