package edu.instic.edi.view;

import edu.instic.edi.view.components.BotaoTema;
import edu.instic.edi.view.forms.Formulario;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;

//O StackPanel adicionar os componente de forma empilhada, um acima do outro
public class MainLayout extends StackPane {

    public MainLayout() {
        Navegador navegador = new Navegador();
        BotaoTema btnTema = new BotaoTema();

        // Adiciona o contentor do navegador e o botão de tema por cima
        this.getChildren().addAll(navegador.getContentor(), btnTema);

        // 3. Configurar a posição do botão (Canto inferior direito)
        StackPane.setAlignment(btnTema, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(btnTema, new Insets(25)); // 20px de margem

        // Inicia a aplicação mostrando o Formulário de Login
        Formulario formulario = new Formulario(navegador);
        navegador.navegarPara(formulario);
    }
}