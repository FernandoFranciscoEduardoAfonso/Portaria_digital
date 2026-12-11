package edu.instic.edi.dao;

import edu.instic.edi.model.entities.Login;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LoginDAO {
    public void inserir(Login login, Connection conexao) throws SQLException {
        String sql = "INSERT INTO login (username, senhaHash, idUsuario) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, login.getUsername());
            stmt.setString(2, login.getSenhaHash());
            stmt.setInt(3, login.getIdUsuario());
            stmt.executeUpdate();
        }
    }

    public void manterLogado(String username, Connection conexao) throws SQLException{
        String sql = "UPDATE login SET logado = ? WHERE username = ?";
        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1, 1);
            stmt.setString(2, username);
            stmt.executeUpdate();
        }
    }

    //vai deslogar o usuário logado
    public void deslogar(Connection conexao) throws SQLException{
        String sql = "UPDATE login SET logado = ? WHERE logado = ?";
        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1, 0);
            stmt.setInt(2, 1);
            stmt.executeUpdate();
        }
    }

    public void atualizar(int id, Login login, Connection conexao) throws SQLException{
        String sql = "UPDATE usuario SET username = ?, senhaHash = ? WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setString(1, login.getUsername());
            stmt.setString(2, login.getSenhaHash());
            stmt.setInt(3, id);
            stmt.executeUpdate();
        }
    }

    public void eliminar(int id, Connection conexao) throws SQLException{
        String sql = "DELETE login WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
           stmt.setInt(1, id);
           stmt.executeUpdate();
        }
    }

    public Login buscarLogado(Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM login " +
                "LEFT JOIN usuario ON login.id_usuario = usuario.id " +
                "WHERE logado = ?";
        Login login = null;
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, 1);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    login = new Login();
                    login.setId(rs.getInt("id"));
                    login.setUsername(rs.getString("username"));
                    login.setSenhaHash(rs.getString("senha_hash"));
                    login.setIdUsuario(rs.getInt("id_usuario"));
                    login.setUltimoLogin((LocalDateTime) (rs.getObject("ultimo_login")));
                    login.setLogado(rs.getInt("logado") == 1);
                    login.setNomeUsuario(rs.getString("nome_usuario"));
                }
            }
        }
        return login;
    }

    public Login buscarPorId(int id, Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM login " +
                "LEFT JOIN usuario ON login.id_usuario = usuario.id " +
                "WHERE id = ?";
        Login login = null;
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    login = new Login();
                    login.setId(rs.getInt("id"));
                    login.setUsername(rs.getString("username"));
                    login.setSenhaHash(rs.getString("senha_hash"));
                    login.setIdUsuario(rs.getInt("id_usuario"));
                    login.setUltimoLogin((LocalDateTime) (rs.getObject("ultimo_login")));
                    login.setNomeUsuario(rs.getString("nome_usuario"));
                }
            }
        }
        return login;
    }

    public Login buscarPorUsername(String username, Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM login " +
                "LEFT JOIN usuario ON login.id_usuario = usuario.id " +
                "WHERE username = ?";
        Login login = null;
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    login = new Login();
                    login.setId(rs.getInt("id"));
                    login.setUsername(rs.getString("username"));
                    login.setSenhaHash(rs.getString("senha_hash"));
                    login.setIdUsuario(rs.getInt("id_usuario"));
                    login.setUltimoLogin((LocalDateTime) (rs.getObject("ultimo_login")));
                    login.setNomeUsuario(rs.getString("nome_usuario"));
                }
            }
        }
        return login;
    }

    public List<Login> listarTodos(Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM login " +
                "LEFT JOIN usuario ON login.id_usuario = usuario.id";

        List<Login> lista = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Login login = new Login();
                login.setId(rs.getInt("id"));
                login.setUsername(rs.getString("username"));
                login.setSenhaHash(rs.getString("senha_hash"));
                login.setIdUsuario(rs.getInt("id_usuario"));
                login.setUltimoLogin((LocalDateTime) (rs.getObject("ultimo_login")));
                login.setNomeUsuario(rs.getString("nome_usuario"));
                lista.add(login);
            }
        }
        return lista;
    }
}