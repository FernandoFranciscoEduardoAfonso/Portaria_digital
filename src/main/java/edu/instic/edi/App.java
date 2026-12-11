package edu.instic.edi;

import atlantafx.base.theme.PrimerLight; // Ou Dracula, se preferires começar com ele
import edu.instic.edi.view.MainLayout;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // Aplicar o Tema Inicial (Global)
        Application.setUserAgentStylesheet(new PrimerLight().getUserAgentStylesheet());

        // Criar a View Principal (Agora chamamos o MainLayout que engloba tudo)
        MainLayout telaPrincipal = new MainLayout();

        // Configurar a Janela
        configurarJanela(stage, telaPrincipal);

        // Mostrar a janela
        stage.show();
    }

    // Criar e mostrar a janela
    private void configurarJanela(Stage stage, Pane telaPrincipal) {
        Scene scene = new Scene(telaPrincipal);
        stage.setTitle("INSTIC - Portaria Digital");
        // Adiciona o ficheiro CSS à janela global
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setMaximized(true); // Ocupar todo o ecrã
        stage.setResizable(false); // Não permitir redimensionar
    }

    public static void main(String[] args) {
        launch(args);
    }
}

//o stage (Palco) - representa a janela global da aplicação (onde fica o botões Maximizar, Fechar e etc)
//o scene (Cena/Cenário) - é cada cena/cenário exibido na janela (permite criar a navegação)
//root (Actor) - formulário principal, o conteúdo colocado na scene
//É que nem um teatro: a ator fica dentro do cenário e o cenário é colocado no palco
