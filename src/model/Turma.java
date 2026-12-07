package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
        
    String codigo;
    Professor professor;
    Curso curso;
    List<Aluno> listaAlunos = new ArrayList<>();
    List<Avaliacao> listaAvaliacoes = new ArrayList<>();
    
    public Turma(String codigo, Professor professor, Curso curso){
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
    }
    
    public void adicionarAluno(Aluno aluno){
        listaAlunos.add(aluno);
    }
    
    public void adicionarAvaliacao(Avaliacao avaliacao){
        listaAvaliacoes.add(avaliacao);
    }
    
    public void removerAluno(Aluno aluno){
        listaAlunos.remove(aluno);
    }
    
    public void exibirResumo(){
        System.out.println("Turma " + this.codigo);
        System.out.println("Professor " + this.professor.nome);
        System.out.println("Curso de " + this.curso.nome);
        System.out.println(listaAlunos.size() + " alunos matriculados");
    }
    
    public String getCodigo() {
    return this.codigo;
}    
    
    public List<Aluno> getListaAlunos() {
    return listaAlunos;
}

    public boolean possuiAluno(Aluno aluno) {
    return listaAlunos.contains(aluno);
}

    
}
