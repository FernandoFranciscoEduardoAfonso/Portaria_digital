package edu.instic.edi.view.forms;

import atlantafx.base.theme.Styles;
import edu.instic.edi.controller.LoginController;
import edu.instic.edi.view.Layouts.AdminLayout;
import edu.instic.edi.view.Navegador;
import edu.instic.edi.view.components.Botao;
import edu.instic.edi.view.components.CampoPassword;
import edu.instic.edi.view.components.CampoTexto;
import edu.instic.edi.view.components.MeuLabel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import java.net.URI;

//O HBox divide horizontalmente
public class Formulario extends HBox {
    private Navegador navegador;

    public Formulario(Navegador navegador) {
        //this.setStyle("-fx-background-color: #ffffff;");
        this.navegador = navegador;
        // Lado Esquerdo (imagem)
        StackPane ladoEsquerdo = ladoEsquerdo();
        // Faz este lado esquerdo crescer e ocupar o espaço restante
        HBox.setHgrow(ladoEsquerdo, Priority.ALWAYS);

        //Lado Direito (Conteúdo)
        VBox ladoDireito = ladoDireito();

        this.getChildren().addAll(ladoEsquerdo, ladoDireito);
    }

//    public StackPane ladoEsquerdo(){
//        //final String URL_IMAGEM = "https://lh3.googleusercontent.com/d/12chrse0CDaEaBrIsLYJhiM3zXBVWD8wK"; //imagem do portal do daac
//        String image = getClass().getResource("/images/instic_bg.png").toExternalForm(); //Busca a imagem da pasta resources e o método toExternalForm converte a url em string
//        StackPane painel = new StackPane();
//        painel.setStyle(
//                "-fx-background-color: linear-gradient(rgba(15, 23, 42, 0.80), rgba(15, 23, 42, 0.90)), transparent; " +
//                        "-fx-background-image: url('" + image + "'); " +
//                        "-fx-background-size: auto, cover; " +
//                        "-fx-background-position: center center, center center; " +
//                        "-fx-background-repeat: no-repeat, no-repeat;"
//        );
//        return painel;
//    }


    public StackPane ladoEsquerdo(){
        //final String URL_IMAGEM = "https://lh3.googleusercontent.com/d/12chrse0CDaEaBrIsLYJhiM3zXBVWD8wK"; //imagem do portal do daac
        String image = getClass().getResource("/images/instic_bg.png").toExternalForm(); //Busca a imagem da pasta resources e o método toExternalForm converte a url em string

        StackPane painel = new StackPane();

        // Fundo principal com a imagem do INSTIC
        painel.setStyle(
                "-fx-background-color: linear-gradient(rgba(15, 23, 42, 0.80), rgba(15, 23, 42, 0.90)), transparent; " +
                        "-fx-background-image: url('" + image + "'); " +
                        "-fx-background-size: auto, cover; " +
                        "-fx-background-position: center center, center center; " +
                        "-fx-background-repeat: no-repeat, no-repeat;"
        );

        // Container que vai segurar o logo e o texto, com o gradiente transparente para escuro
        VBox containerLogotipo = new VBox(20);
        containerLogotipo.setAlignment(Pos.BOTTOM_LEFT);
        containerLogotipo.setPadding(new Insets(40));
        containerLogotipo.setMaxWidth(Double.MAX_VALUE); // Ocupa toda a largura do painel

        // Gradiente: de baixo (escuro) para cima (transparente)
        containerLogotipo.setStyle("-fx-background-color: linear-gradient(to top, rgba(0, 0, 0, 0.9), rgba(0, 0, 0, 0.0));");

        // Carrega a imagem do logotipo
        ImageView logoImagem = new ImageView(new Image(getClass().getResourceAsStream("/images/instic_logo_branco.png")));
        logoImagem.setFitWidth(300); // Ajusta a largura do logo
        logoImagem.setPreserveRatio(true); // Mantém a proporção da imagem

        // Texto em baixo do logotipo
        Label labelTexto = new Label("Portaria digital - Controlo de entrada e saída");
        labelTexto.setStyle("-fx-text-fill: #ececef; -fx-font-weight: bold; -fx-font-size: 22px;");

        // Adiciona o logo e o texto ao container
        containerLogotipo.getChildren().addAll(logoImagem, labelTexto);

        // Adiciona o container ao painel principal e fixa-o no fundo
        painel.getChildren().add(containerLogotipo);
        StackPane.setAlignment(containerLogotipo, Pos.BOTTOM_CENTER);

        return painel;
    }

    public VBox ladoDireito(){
        VBox box = new VBox(12);//gap entre os elementos
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(60));
        box.setPrefWidth(600); // Largura base para o lado do formulário
        box.setMinWidth(600);

        // 4. Criar os Componentes
        Label titulo = new Label("Iniciar Sessão");
        titulo.getStyleClass().add(Styles.TITLE_2);

        MeuLabel labelUsername = new MeuLabel("Nome de usuário");
        CampoTexto campoUsername = new CampoTexto("Digite o seu nome de usuário");

        MeuLabel labelSenha = new MeuLabel("Senha");
        CampoPassword campoSenha = new CampoPassword("Digite a sua senha");

        Botao btnEntrar = new Botao("Entrar", Styles.ACCENT); // Azul
        btnEntrar.setStyle("-fx-font-weight: bold");
        btnEntrar.setTextFill(Color.WHITE);

        Botao btnEsqueciSenha = new Botao("Esqueci a senha!");
        btnEsqueciSenha.getStyleClass().addAll(Styles.FLAT);


        //Ação
        btnEntrar.setOnAction(e -> LoginController.iniciarSessao(navegador, campoUsername.getText(), campoSenha.getText()));

        // Adicionar componentes ao lado direito
        box.getChildren().addAll(titulo, labelUsername, campoUsername, labelSenha, campoSenha, btnEntrar, btnEsqueciSenha);
        return box;
    }

}