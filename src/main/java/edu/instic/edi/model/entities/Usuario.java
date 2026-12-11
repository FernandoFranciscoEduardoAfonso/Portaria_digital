package edu.instic.edi.model.entities;

import java.time.LocalDateTime;

public class Usuario {
    private int id;
    private String nome;
    private String nif;
    private String perfil; // "aluno", "professor", "colaborador"
    private String acesso; // "admin", "seguranca", "sem_acesso"
    private String areaAtuacao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    // Construtor vazio (necessário para o DAO)
    public Usuario() {}

    // Construtor completo (útil para testes e Seeder)
    public Usuario(String nome, String nif, String perfil, String acesso, String areaAtuacao) {
        this.nome = nome;
        this.nif = nif;
        this.perfil = perfil;
        this.acesso = acesso;
        this.areaAtuacao = areaAtuacao;
    }

    // GETTERS E SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getNif() { return nif; }
    public void setNif(String nif) { this.nif = nif; }

    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }

    public String getAcesso() { return acesso; }
    public void setAcesso(String acesso) { this.acesso = acesso; }

    public String getAreaAtuacao() { return areaAtuacao; }
    public void setAreaAtuacao(String areaAtuacao) { this.areaAtuacao = areaAtuacao; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }

    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }

    // Método auxiliar para facilitar a leitura do objeto
    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nome=" + nome + ", nif=" + nif + "]";
    }
}