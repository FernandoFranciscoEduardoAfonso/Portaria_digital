package edu.instic.edi.database;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void criarTabelas() {
        Connection conexao = DbConnection.obterConexao();

        // Lê o ficheiro schema.sql da pasta resources/db
        try (InputStream is = DatabaseInitializer.class.getClassLoader().getResourceAsStream("db/schema.sql")) {

            if (is == null) {
                throw new RuntimeException("Ficheiro schema.sql não encontrado na pasta resources/db/");
            }

            // Lê o conteúdo do ficheiro linha por linha
            BufferedReader leitor = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
            StringBuilder scriptSql = new StringBuilder();
            String linha;

            while ((linha = leitor.readLine()) != null) {
                // Ignora linhas vazias ou comentários (que começam com --)
                if (!linha.trim().isEmpty() && !linha.trim().startsWith("--")) {
                    scriptSql.append(linha).append("\n");
                }
            }
            leitor.close();

            // Divide o script por ponto e vírgula para executar um comando de cada vez
            String[] comandos = scriptSql.toString().split(";");

            try (Statement stmt = conexao.createStatement()) {
                for (String comando : comandos) {
                    if (!comando.trim().isEmpty()) {
                        stmt.execute(comando);
                    }
                }
            }
            System.out.println("Tabelas criadas/verificadas com sucesso!");

        } catch (Exception e) {
            System.err.println("Erro ao inicializar tabelas: " + e.getMessage());
        }
    }
}