package edu.instic.edi;

import atlantafx.base.theme.PrimerLight;
import atlantafx.base.theme.Styles;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class AppAntigo2 extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Aplicar o Tema Moderno do AtlantaFX
        Application.setUserAgentStylesheet(new PrimerLight().getUserAgentStylesheet());

        // 2. Criar o Painel Principal (VBox)
        VBox painelPrincipal = new VBox(20); // Espaçamento de 20px entre os elementos
        painelPrincipal.setAlignment(Pos.CENTER); // Centrar tudo
        painelPrincipal.setPadding(new Insets(40)); // Margem interna

        // Definir o fundo azul marinho (Navy Blue) diretamente no painel
        painelPrincipal.setStyle("-fx-background-color: #f0f9ff;");

        // 3. Criar os Componentes
        Label titulo = new Label("Teste de Interface - Portaria Digital");
        // Como o fundo é escuro, forçamos o texto a branco
        titulo.setTextFill(Color.valueOf("#1A2B56"));
        titulo.setFont(Font.font("System", FontWeight.BOLD, 20));

        TextField campoTexto = new TextField();
        campoTexto.setPromptText("Digite o Nº de Processo...");
        // Aplicar um estilo de tamanho do AtlantaFX (opcional)
        campoTexto.getStyleClass().add(Styles.TEXT_NORMAL);
        campoTexto.setMaxWidth(300); // Limitar a largura do campo

        Button botaoAcao = new Button("Registar Entrada");
        // Aplicar a cor de destaque (accent) do AtlantaFX ao botão
        botaoAcao.getStyleClass().add(Styles.ACCENT);

        // Ação do botão (só para testar o clique)
        botaoAcao.setOnAction(e -> {
            String texto = campoTexto.getText();
            if (texto.isEmpty()) {
                System.out.println("O campo está vazio!");
            } else {
                System.out.println("Botão clicado! O utilizador digitou: " + texto);
                campoTexto.clear();
            }
        });

        // 4. Adicionar os componentes ao painel
        painelPrincipal.getChildren().addAll(titulo, campoTexto, botaoAcao);

        // 5. Configurar a Cena e a Janela
        Scene scene = new Scene(painelPrincipal, 600, 400);
        stage.setTitle("INSTIC - Teste de UI");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}