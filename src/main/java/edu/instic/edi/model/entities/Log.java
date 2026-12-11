package edu.instic.edi.model.entities;

import java.time.LocalDateTime;

public class Log {
    private int id;
    private Integer idUsuario; // Usamos Integer (objeto) porque pode ser NULL se for visitante
    private String nomeVisitante;
    private String nifVisitante;
    private LocalDateTime dataEntrada;
    private LocalDateTime dataSaida; // Se for null, a pessoa ainda está dentro
    private String motivoVisita;
    private String tipoSaida;
    private String nomeUsuario;

    public Log() {}

    // GETTERS E SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNomeVisitante() { return nomeVisitante; }
    public void setNomeVisitante(String nomeVisitante) { this.nomeVisitante = nomeVisitante; }

    public String getNifVisitante() { return nifVisitante; }
    public void setNifVisitante(String nifVisitante) { this.nifVisitante = nifVisitante; }

    public LocalDateTime getDataEntrada() { return dataEntrada; }
    public void setDataEntrada(LocalDateTime dataEntrada) { this.dataEntrada = dataEntrada; }

    public LocalDateTime getDataSaida() { return dataSaida; }
    public void setDataSaida(LocalDateTime dataSaida) { this.dataSaida = dataSaida; }

    public String getMotivoVisita() { return motivoVisita; }
    public void setMotivoVisita(String motivoVisita) { this.motivoVisita = motivoVisita; }

    public String getTipoSaida() { return tipoSaida; }
    public void setTipoSaida(String tipoSaida) { this.tipoSaida = tipoSaida; }

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }


}