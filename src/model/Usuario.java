package model;

public abstract class Usuario {

    protected String nome;
    protected String login;
    protected String senha;

    public Usuario(String nome, String login, String senha) {
        if (nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }

        if (login.isBlank()) {
            throw new IllegalArgumentException("Login inválido");
        }

        if (senha.isBlank()) {
            throw new IllegalArgumentException("Senha inválida");
        }

        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }
}
