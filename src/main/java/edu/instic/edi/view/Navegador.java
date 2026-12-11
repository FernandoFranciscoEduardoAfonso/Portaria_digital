package edu.instic.edi.view;

import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class Navegador {

    // O contentor onde as páginas serão desenhadas
    private final StackPane contentorPrincipal;

    public Navegador() {
        this.contentorPrincipal = new StackPane();
    }

    // Retorna o painel para ser colocado na janela principal
    public Pane getContentor() {
        return contentorPrincipal;
    }

    // Método para trocar de página
    public void navegarPara(Pane novaPagina) {
        contentorPrincipal.getChildren().clear(); // Limpa a página anterior
        contentorPrincipal.getChildren().add(novaPagina); // Adiciona a nova
    }
}