package edu.instic.edi.database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseManager {

   //Método principal chamado no inicio da aplicação (App.java)
    public static void iniciarBaseDados() {
        System.out.println("A iniciar a base de dados...");
        DatabaseInitializer.criarTabelas();
        DatabaseSeeder.popularDadosIniciais();
    }

   //Método de RESET: Apaga todas as tabelas, recria e volta a inserir os dados iniciais.
    public static void reiniciarBaseDados() {
        System.out.println("A reiniciar a base de dados...");
        Connection conexao = DbConnection.obterConexao();

        // Lista de tabelas na ORDEM INVERSA das chaves estrangeiras
        String[] tabelas = {"logs", "perfil_aluno", "perfil_professor", "login", "usuario", "curso", "departamento"};

        try (Statement stmt = conexao.createStatement()) {
            // Desliga temporariamente as chaves estrangeiras para permitir apagar as tabelas
            stmt.execute("PRAGMA foreign_keys = OFF;");

            for (String tabela : tabelas) {
                stmt.execute("DROP TABLE IF EXISTS " + tabela);
            }

            // Volta a ligar as chaves estrangeiras
            stmt.execute("PRAGMA foreign_keys = ON;");

            // Recria a estrutura e insere os dados iniciais novamente
            iniciarBaseDados();
            System.out.println("Base de dados reiniciada com sucesso!");

        } catch (Exception e) {
            System.err.println("Falha ao reiniciar a base de dados: " + e.getMessage());
        }
    }
}