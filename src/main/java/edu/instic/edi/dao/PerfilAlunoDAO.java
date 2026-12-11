package edu.instic.edi.dao;

import edu.instic.edi.model.entities.PerfilAluno;
import edu.instic.edi.model.entities.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PerfilAlunoDAO {
    public void inserir(PerfilAluno perfilAluno, Connection conexao) throws SQLException {
        String sql = "INSERT INTO perfil_aluno (id_usuario, id_curso, ano_academico, turma, turno, sala, numero_processo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, perfilAluno.getIdUsuario());
            stmt.setInt(2, perfilAluno.getIdCurso());
            stmt.setString(3, perfilAluno.getAnoAcademico());
            stmt.setString(4, perfilAluno.getTurma());
            stmt.setString(5, perfilAluno.getTurno());
            stmt.setString(6, perfilAluno.getSala());
            stmt.setString(7, perfilAluno.getNumeroProcesso());
            stmt.executeUpdate();
        }
    }

    public void atualizar(int id, PerfilAluno perfilAluno, Connection conexao) throws SQLException{
        String sql = "UPDATE perfilAluno SET ano_academico = ?, turma = ?, turno = ?, sala = ? WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setString(1, perfilAluno.getAnoAcademico());
            stmt.setString(2, perfilAluno.getTurma());
            stmt.setString(3, perfilAluno.getTurno());
            stmt.setString(4, perfilAluno.getSala());
            stmt.setInt(5, id);
            stmt.executeUpdate();
        }
    }

    public void eliminar(int id, Connection conexao) throws SQLException{
        String sql = "DELETE perfilAluno WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
           stmt.setInt(1, id);
           stmt.executeUpdate();
        }
    }

    public PerfilAluno buscarPorId(int id, Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM perfil_aluno " +
                "LEFT JOIN usuario ON perfil_aluno.id_usuario = usuario.id " +
                "WHERE id = ?";
        PerfilAluno perfilAluno = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    perfilAluno = new PerfilAluno();
                    perfilAluno.setId(rs.getInt("id"));
                    perfilAluno.setIdUsuario(rs.getInt("id_usuario"));
                    perfilAluno.setIdCurso(rs.getInt("id_curso"));
                    perfilAluno.setAnoAcademico(rs.getString("ano_academico"));
                    perfilAluno.setTurma(rs.getString("turma"));
                    perfilAluno.setTurno(rs.getString("turno"));
                    perfilAluno.setSala(rs.getString("sala"));
                    perfilAluno.setNumeroProcesso(rs.getString("numero_processo"));
                    perfilAluno.setNomeUsuario(rs.getString("nome_usuario"));
                }
            }
        }
        return perfilAluno;
    }

    public List<PerfilAluno> listarTodos(Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM perfil_aluno " +
                "LEFT JOIN usuario ON perfil_aluno.id_usuario = usuario.id";
        List<PerfilAluno> lista = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PerfilAluno perfilAluno = new PerfilAluno();
                perfilAluno.setId(rs.getInt("id"));
                perfilAluno.setIdUsuario(rs.getInt("id_usuario"));
                perfilAluno.setIdCurso(rs.getInt("id_curso"));
                perfilAluno.setAnoAcademico(rs.getString("ano_academico"));
                perfilAluno.setTurma(rs.getString("turma"));
                perfilAluno.setTurno(rs.getString("turno"));
                perfilAluno.setSala(rs.getString("sala"));
                perfilAluno.setNumeroProcesso(rs.getString("numero_processo"));
                perfilAluno.setNomeUsuario(rs.getString("nome_usuario"));
                lista.add(perfilAluno);
            }
        }
        return lista;
    }
}