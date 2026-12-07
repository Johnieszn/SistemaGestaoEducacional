package model;

public class Professor extends Usuario implements Autenticacao, Relatorio {

    String especialidade;
    String registro;

    public Professor(String nome, String especialidade, String registro, String login, String senha) {
        super(nome, login, senha);

        if (especialidade.isBlank()) {
            throw new IllegalArgumentException("Especialidade inválida");
        }

        if (registro.isBlank()) {
            throw new IllegalArgumentException("Registro inválido");
        }

        this.especialidade = especialidade;
        this.registro = registro;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }
    
    @Override
    public void gerarRelatorio() {
        System.out.println("=== RELATORIO DO PROFESSOR ===");
        System.out.println("Nome: " + this.nome);
        System.out.println("Especialidade: " + this.especialidade);
        System.out.println("Registro: " + this.registro);
}

    public String getRegistro() {
    return this.registro;
}
    
}
