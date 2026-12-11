package edu.instic.edi.dao;

import edu.instic.edi.model.entities.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    //o throws empurra o erro para cima (para quem chamou o método)
    //Visto que os métodos no dao só interagem com a BD mas não tratam as excepções
    public void inserir(Usuario usuario, Connection conexao) throws SQLException {
        String sql = "INSERT INTO usuario (nome, nif, perfil, acesso, area_atuacao) VALUES (?, ?, ?, ?, ?)";

        // O PreparedStatement protege contra SQL Injection
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getNif());
            stmt.setString(3, usuario.getPerfil());
            stmt.setString(4, usuario.getAcesso());
            stmt.setString(5, usuario.getAreaAtuacao());
            stmt.executeUpdate();
        }
    }

    public void atualizar(int id, Usuario usuario, Connection conexao) throws SQLException{
        String sql = "UPDATE usuario SET nome = ?, nif = ?, perfil = ?, acesso = ?, areaAtuacao = ? WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getNif());
            stmt.setString(3, usuario.getPerfil());
            stmt.setString(4, usuario.getAcesso());
            stmt.setString(5, usuario.getAreaAtuacao());
            stmt.setInt(6, id);
            stmt.executeUpdate();
        }
    }

    public void eliminar(int id, Connection conexao) throws SQLException{
        String sql = "DELETE usuario WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
           stmt.setInt(1, id);
           stmt.executeUpdate();
        }
    }

    public Usuario buscarPorId(int id, Connection conexao) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE id = ?";
        Usuario usuario = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNome(rs.getString("nome"));
                    usuario.setNif(rs.getString("nif"));
                    usuario.setPerfil(rs.getString("perfil"));
                    usuario.setAcesso(rs.getString("acesso"));
                    usuario.setAreaAtuacao(rs.getString("area_atuacao"));
                }
            }
        }
        return usuario;
    }

    public List<Usuario> listarTodos(Connection conexao) throws SQLException {
        String sql = "SELECT * FROM usuario";
        List<Usuario> lista = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setNif(rs.getString("nif"));
                usuario.setPerfil(rs.getString("perfil"));
                usuario.setAcesso(rs.getString("acesso"));
                usuario.setAreaAtuacao(rs.getString("area_atuacao"));
                lista.add(usuario);
            }
        }
        return lista;
    }
}