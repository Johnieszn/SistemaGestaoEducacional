package model;
public class Avaliacao {

private Double nota;
private String descricao;
private Aluno aluno;

public Avaliacao(String descricao, Aluno aluno){
    this.descricao = descricao;
    this.aluno = aluno;
}

public void atribuirNota(double valor){
    if (valor <0 || valor >10){
        throw new IllegalArgumentException("Nota inválida");
    } else {
        this.nota = valor;
    }
}

public Double getNota(){
    return this.nota;
}

public String getDescricao(){
    return this.descricao;
}

public String getAluno(){
    return this.aluno.nome;
}

}
