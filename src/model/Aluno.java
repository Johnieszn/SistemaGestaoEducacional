package model;

public class Aluno extends Usuario implements Autenticacao, Relatorio {

    String matricula;
    String curso;

    public Aluno(String nome, String matricula, String curso, String login, String senha) {
        super(nome, login, senha);

        if (matricula.isBlank()) {
            throw new IllegalArgumentException("Matrícula inválida");
        }

        if (curso.isBlank()) {
            throw new IllegalArgumentException("Curso inválido");
        }

        this.matricula = matricula;
        this.curso = curso;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }
    
@Override
public void gerarRelatorio() {
    System.out.println("=== RELATORIO DO ALUNO ===");
    System.out.println("Nome: " + this.nome);
    System.out.println("Matricula: " + this.matricula);
    System.out.println("Curso: " + this.curso);
}

public String getMatricula() {
    return this.matricula;
}
    
}
