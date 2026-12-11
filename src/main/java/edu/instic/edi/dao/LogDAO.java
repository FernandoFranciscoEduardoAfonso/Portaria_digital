package edu.instic.edi.dao;

import edu.instic.edi.model.entities.Log;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LogDAO {
    public void inserir(Log log, Connection conexao) throws SQLException {
        String sql = "INSERT INTO log (id_usuario, nome_visitante, nif_visitante, data_entrada, data_saida, motivo_visita, tipo_saida ) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, log.getIdUsuario());
            stmt.setString(2, log.getNomeVisitante());
            stmt.setString(3, log.getNifVisitante());
            stmt.setObject(4, log.getDataEntrada());
            stmt.setObject(5, log.getDataSaida());
            stmt.setString(6, log.getMotivoVisita());
            stmt.setString(7, log.getTipoSaida());
            stmt.executeUpdate();
        }
    }

    public void atualizar(int id, Log log, Connection conexao) throws SQLException{
        String sql = "UPDATE log SET nome_visitante = ?, nif_visitante = ?, data_entrada = ?, data_saida = ?, motivo_visita = ?, tipo_saida = ? WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setString(1, log.getNomeVisitante());
            stmt.setString(2, log.getNifVisitante());
            stmt.setObject(3, log.getDataEntrada());
            stmt.setObject(4, log.getDataSaida());
            stmt.setString(5, log.getMotivoVisita());
            stmt.setString(6, log.getTipoSaida());
            stmt.setInt(7, id);
            stmt.executeUpdate();
        }
    }

    public void eliminar(int id, Connection conexao) throws SQLException{
        String sql = "DELETE log WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
           stmt.setInt(1, id);
           stmt.executeUpdate();
        }
    }

    public Log buscarPorId(int id, Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM log " +
                "LEFT JOIN usuario ON log.id_usuario = usuario.id " +
                "WHERE id = ?";
        Log log = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    log = new Log();
                    log.setId(rs.getInt("id"));
                    log.setIdUsuario(rs.getInt("id_usuario"));
                    log.setNomeVisitante(rs.getString("nome_visitante"));
                    log.setNifVisitante(rs.getString("nif_visitante"));
                    log.setDataEntrada((LocalDateTime) rs.getObject("data_entrada"));
                    log.setDataSaida((LocalDateTime) rs.getObject("data_saida"));
                    log.setMotivoVisita(rs.getString("motivo_visita"));
                    log.setTipoSaida(rs.getString("tipo_saida"));
                    log.setNomeUsuario(rs.getString("nome_usuario"));
                }
            }
        }
        return log;
    }

    public List<Log> listarTodos(Connection conexao) throws SQLException {
        String sql = "SELECT *, nome as nome_usuario FROM log " +
                "LEFT JOIN usuario ON log.id_usuario = usuario.id";
        List<Log> lista = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Log log = new Log();
                log.setId(rs.getInt("id"));
                log.setIdUsuario(rs.getInt("id_usuario"));
                log.setNomeVisitante(rs.getString("nome_visitante"));
                log.setNifVisitante(rs.getString("nif_visitante"));
                log.setDataEntrada((LocalDateTime) rs.getObject("data_entrada"));
                log.setDataSaida((LocalDateTime) rs.getObject("data_saida"));
                log.setMotivoVisita(rs.getString("motivo_visita"));
                log.setTipoSaida(rs.getString("tipo_saida"));
                log.setNomeUsuario(rs.getString("nome_usuario"));
                lista.add(log);
            }
        }
        return lista;
    }
}