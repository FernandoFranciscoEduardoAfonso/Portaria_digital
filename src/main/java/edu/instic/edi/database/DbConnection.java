package edu.instic.edi.database;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    // Caminho onde o ficheiro SQLite será guardado (junto ao schema.sql)
    private static final String CAMINHO_BANCO = "src/main/resources/db/portaria_digital.db";
    private static final String URL = "jdbc:sqlite:" + CAMINHO_BANCO;

    // garante que só existe uma conexão aberta
    private static DbConnection instancia;
    private Connection conexao;

    private DbConnection() {
        try {
            // 1. Carrega explicitamente a classe do driver do SQLite
            Class.forName("org.sqlite.JDBC");

            // 2. Garante que a pasta "db" existe antes de criar o ficheiro
            File pasta = new File("src/main/resources/db");
            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            // 3. Abre a conexão com o ficheiro .db
            this.conexao = DriverManager.getConnection(URL);

            // Ativa chaves estrangeiras (o SQLite desativa por padrão)
            this.conexao.createStatement().execute("PRAGMA foreign_keys = ON;");

        } catch (ClassNotFoundException e) {
            // Erro se a biblioteca não estiver no pom.xml
            throw new RuntimeException("Driver do SQLite não encontrado. Verifique o pom.xml.", e);
        } catch (SQLException e) {
            // Erro se o caminho do ficheiro for inválido ou não tiver permissões
            throw new RuntimeException("Erro ao ligar à base de dados: " + e.getMessage(), e);
        }
    }

    // Método para obter a conexão
    public static Connection obterConexao() {
        try {
            // Se não existir instância ou se a conexão foi fechada, cria uma nova
            if (instancia == null || instancia.conexao.isClosed()) {
                instancia = new DbConnection();
            }
            System.out.println("Conexão feita com sucesso!");
        } catch (SQLException e) {
            // Se falhar ao verificar se está fechada, força nova conexão
            instancia = new DbConnection();
        }
        return instancia.conexao;
    }

    // Método para fechar a ligação (chamado ao fechar o programa)
    public static void fecharConexao() {
        if (instancia != null && instancia.conexao != null) {
            try {
                instancia.conexao.close();
                System.out.println("Conexão à base de dados fechada.");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar base de dados: " + e.getMessage());
            }
        }
    }
}