package edu.instic.edi.model.entities;

import java.time.LocalDateTime;

public class Login {
    private int id;
    private String username;
    private String senhaHash;
    private int idUsuario;
    private LocalDateTime ultimoLogin;
    private boolean logado;
    private String nomeUsuario;

    public Login() {}

    public Login(String username, String senhaHash, int idUsuario) {
        this.username = username;
        this.senhaHash = senhaHash;
        this.idUsuario = idUsuario;
    }

    public Login(String username, String senhaHash) {
        this.username = username;
        this.senhaHash = senhaHash;
    }

    // GETTERS E SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public LocalDateTime getUltimoLogin() { return ultimoLogin; }
    public void setUltimoLogin(LocalDateTime ultimoLogin) { this.ultimoLogin = ultimoLogin; }

    public String getNomeUsuario() {return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario;}

    public boolean isLogado() { return logado; }
    public void setLogado(boolean logado) {  this.logado = logado; }
}