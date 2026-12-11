package edu.instic.edi.dao;

import edu.instic.edi.model.entities.PerfilProfessor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PerfilProfessorDAO {
    public void inserir(PerfilProfessor perfilProfessor, Connection conexao) throws SQLException {
        String sql = "INSERT INTO perfil_professor (id_usuario, id_departamento, cargo) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, perfilProfessor.getIdUsuario());
            stmt.setInt(2, perfilProfessor.getIdDepartamento());
            stmt.setString(3, perfilProfessor.getCargo());
            stmt.executeUpdate();
        }
    }

    public void atualizar(int id, PerfilProfessor perfilProfessor, Connection conexao) throws SQLException{
        String sql = "UPDATE perfilProfessor SET id_departamento = ?, cargo = ? WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1, perfilProfessor.getIdDepartamento());
            stmt.setString(2, perfilProfessor.getCargo());
            stmt.setInt(3, id);
            stmt.executeUpdate();
        }
    }

    public void eliminar(int id, Connection conexao) throws SQLException{
        String sql = "DELETE perfilProfessor WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
           stmt.setInt(1, id);
           stmt.executeUpdate();
        }
    }

    public PerfilProfessor buscarPorId(int id, Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM perfil_professor " +
                "LEFT JOIN usuario ON perfil_professor.id_usuario = usuario.id " +
                "WHERE id = ?";
        PerfilProfessor perfilProfessor = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    perfilProfessor = new PerfilProfessor();
                    perfilProfessor.setId(rs.getInt("id"));
                    perfilProfessor.setIdUsuario(rs.getInt("id_usuario"));
                    perfilProfessor.setIdDepartamento(rs.getInt("id_departamento"));
                    perfilProfessor.setCargo(rs.getString("cargo"));
                    perfilProfessor.setNomeUsuario(rs.getString("nome_usuario"));
                }
            }
        }
        return perfilProfessor;
    }

    public List<PerfilProfessor> listarTodos(Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM perfil_professor " +
                "LEFT JOIN usuario ON perfil_professor.id_usuario = usuario.id";

        List<PerfilProfessor> lista = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PerfilProfessor perfilProfessor = new PerfilProfessor();
                perfilProfessor.setId(rs.getInt("id"));
                perfilProfessor.setIdUsuario(rs.getInt("id_usuario"));
                perfilProfessor.setIdDepartamento(rs.getInt("id_departamento"));
                perfilProfessor.setCargo(rs.getString("cargo"));
                perfilProfessor.setNomeUsuario(rs.getString("nome_usuario"));
                lista.add(perfilProfessor);
            }
        }
        return lista;
    }
}