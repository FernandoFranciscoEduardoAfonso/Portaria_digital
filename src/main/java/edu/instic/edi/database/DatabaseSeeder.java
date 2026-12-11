package edu.instic.edi.database;

import edu.instic.edi.model.entities.Curso;
import edu.instic.edi.model.entities.Departamento;
import edu.instic.edi.model.entities.Login;
import edu.instic.edi.model.entities.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseSeeder {
    private static int idAdminGerado=-1;

    public static void popularDadosIniciais() {
        Connection conexao = DbConnection.obterConexao();

        try {
            // 1. Verifica se a base de dados já tem utilizadores (evita duplicar dados)
            try (Statement stmt = conexao.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM usuario")) {
                if (rs.next() && rs.getInt(1) > 0) {
                    return; // Já existem dados, cancela o seeder
                }
            }

            //Chamar os seeders
            popularDepartamentos(conexao);
            popularCursos(conexao);
            popularAdmin(conexao);
            popularLoginAdmin(conexao);

            System.out.println("Dados iniciais inseridos com sucesso!");

        } catch (Exception e) {
            System.err.println("Falha ao popular base de dados: " + e.getMessage());
        }
    }

    public static void popularDepartamentos(Connection conexao){
        try {
            Departamento[] departamentos = {
                    new Departamento("Departamento de Engenharia Informática", "DEI", true),//id 1
                    new Departamento("Departamento de Engenharia de Telecomunicações", "DET", true), //id 2
                    new Departamento("Departamento de Informática de Gestão", "DIG", true), //id 3
                    new Departamento("Departamento dos Assuntos Acadêmicos", "DAAC", false) //id 4
            };

            for (Departamento d: departamentos){
                String sql = "INSERT INTO departamento (nome, codigo, tem_curso) VALUES (?, ?, ?)";
                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                    stmt.setString(1, d.getNome());
                    stmt.setString(2, d.getCodigo());
                    stmt.setInt(3, d.isTemCurso()? 1:0); // 1 = True (Tem curso)
                    stmt.executeUpdate();
                }
            }
        } catch (Exception e) {
            System.err.println("Falha ao popular a tabela departamentos: " + e.getMessage());
        }
    }

    public static void popularCursos(Connection conexao){
        try {
            Curso[] cursos = {
                    new Curso("Engenharia Informática", "EI", 1),
                    new Curso("Engenharia de Telecomunicações", "ET", 2),
                    new Curso("Informática de Gestão", "IG", 3),
            };
            for (Curso c: cursos){
                String sql = "INSERT INTO curso (nome, codigo, id_departamento) VALUES (?, ?, ?)";
                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                    stmt.setString(1, c.getNome());
                    stmt.setString(2, c.getCodigo());
                    stmt.setInt(3, c.getIdDepartamento());
                    stmt.executeUpdate();
                }
            }

        } catch (Exception e) {
            System.err.println("Falha ao popular a tabela cursos: " + e.getMessage());
        }
    }

    public static void popularAdmin(Connection conexao){
        try {
            String sql = "INSERT INTO usuario (nome, nif, perfil, acesso) VALUES (?, ?, ?, ?)";

            //Criar o admin
            Usuario usuario = new Usuario("Administrador do Sistema", "000000000", "colaborador", "admin", null);
            try (PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, usuario.getNome());
                stmt.setString(2, usuario.getNif());
                stmt.setString(3, usuario.getPerfil());
                stmt.setString(4, usuario.getAcesso());
                stmt.executeUpdate();

                // O getGeneratedKeys permite-nos obter o ID do utilizador que acabou de ser criado
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    //o rs inicialmente aponta para null, então pulamos para o próxima linha
                    if (rs.next()) {//devolve true se encontrou uma linha com dados
                        idAdminGerado = rs.getInt(1);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Falha ao popular a tabela usuario: " + e.getMessage());
        }
    }

    public static void popularLoginAdmin(Connection conexao){
        try {
            Login login = new Login("admin", "*admin#", idAdminGerado);

            // Criar o Login para o Administrador
            if (idAdminGerado != -1) {
                String sql = "INSERT INTO login (username, senha_hash, id_usuario) VALUES (?, ?, ?)";
                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                    stmt.setString(1, login.getUsername());
                    // Neste momento usamos texto limpo por simplicidade
                    // numa fase seguinte aplicar hash (ex: SHA-256)
                    stmt.setString(2, login.getSenhaHash());
                    stmt.setInt(3, idAdminGerado);
                    stmt.executeUpdate();
                }
            }
        }catch (Exception e) {
            System.err.println("Falha ao popular a tabela login: " + e.getMessage());
        }
    }
}