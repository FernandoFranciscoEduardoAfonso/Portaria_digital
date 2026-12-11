package edu.instic.edi.model.entities;

public class PerfilAluno {
    private int id;
    private int idUsuario;
    private int idCurso;
    private String anoAcademico;
    private String turma;
    private String turno;
    private String sala;
    private String numeroProcesso; // Chave lida pela câmara
    private String nomeUsuario;

    public PerfilAluno() {}

    // GETTERS E SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }
    public String getAnoAcademico() { return anoAcademico; }
    public void setAnoAcademico(String anoAcademico) { this.anoAcademico = anoAcademico; }
    public String getTurma() { return turma; }
    public void setTurma(String turma) { this.turma = turma; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
    public String getSala() { return sala; }
    public void setSala(String sala) { this.sala = sala; }
    public String getNumeroProcesso() { return numeroProcesso; }
    public void setNumeroProcesso(String numeroProcesso) { this.numeroProcesso = numeroProcesso; }
    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }
}