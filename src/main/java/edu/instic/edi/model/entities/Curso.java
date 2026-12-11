package edu.instic.edi.model.entities;

public class Curso {
    private int id;
    private String nome;
    private String codigo;
    private int idDepartamento;

    public Curso() {}
    public Curso(String nome, String codigo, int idDepartamento) {
        this.nome = nome;
        this.codigo = codigo;
        this.idDepartamento = idDepartamento;
    }

    // GETTERS E SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public int getIdDepartamento() { return idDepartamento; }
    public void setIdDepartamento(int idDepartamento) { this.idDepartamento = idDepartamento; }

    // O toString é importante para o ComboBox da Interface Gráfica mostrar o nome do curso
    @Override
    public String toString() { return this.nome; }
}