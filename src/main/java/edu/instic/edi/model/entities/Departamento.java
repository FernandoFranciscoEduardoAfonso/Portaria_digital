package edu.instic.edi.model.entities;

public class Departamento {
    private int id;
    private String nome;
    private String codigo;
    private boolean temCurso;

    public Departamento() {}
    public Departamento(String nome, String codigo, boolean temCurso) {
        this.nome = nome;
        this.codigo = codigo;
        this.temCurso = temCurso;
    }

    // GETTERS E SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public boolean isTemCurso() { return temCurso; }
    public void setTemCurso(boolean temCurso) { this.temCurso = temCurso; }
}