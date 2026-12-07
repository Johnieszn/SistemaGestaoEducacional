
package service;

import java.util.List;
import model.*;
import repository.SistemaRepository;

public class SistemaService {

    private SistemaRepository repository;

    public SistemaService(SistemaRepository repository) {
        this.repository = repository;
    }

    public void cadastrarAluno(Aluno aluno) {
        if (repository.buscarAluno(aluno.getMatricula()) != null) {
            throw new IllegalArgumentException("Matricula ja cadastrada");
        }
        repository.adicionarAluno(aluno);
    }

    public void cadastrarProfessor(Professor professor) {
        if (repository.buscarProfessor(professor.getRegistro()) != null) {
            throw new IllegalArgumentException("Registro ja cadastrado");
        }
        repository.adicionarProfessor(professor);
    }

    public void cadastrarCurso(Curso curso) {
        if (repository.buscarCurso(curso.getCodigo()) != null) {
            throw new IllegalArgumentException("Codigo de curso ja cadastrado");
        }
        repository.adicionarCurso(curso);
    }

    public void criarTurma(String codigo, String registroProfessor, String codigoCurso) {

        if (repository.buscarTurma(codigo) != null) {
            throw new IllegalArgumentException("Turma ja cadastrada");
        }

        Professor professor = repository.buscarProfessor(registroProfessor);
        Curso curso = repository.buscarCurso(codigoCurso);

        if (professor == null) {
            throw new IllegalArgumentException("Professor nao encontrado");
        }

        if (curso == null) {
            throw new IllegalArgumentException("Curso nao encontrado");
        }

        Turma turma = new Turma(codigo, professor, curso);
        repository.adicionarTurma(turma);
    }

   
    public void registrarAvaliacao(String codigoTurma, String matriculaAluno, String descricao, double nota) {

        Turma turma = repository.buscarTurma(codigoTurma);
        Aluno aluno = repository.buscarAluno(matriculaAluno);

        if (turma == null) {
            throw new IllegalArgumentException("Turma nao encontrada");
        }

        if (aluno == null) {
            throw new IllegalArgumentException("Aluno nao encontrado");
        }

        if (!turma.possuiAluno(aluno)) {
            throw new IllegalArgumentException("Aluno nao matriculado nesta turma");
        }

        Avaliacao avaliacao = new Avaliacao(descricao, aluno);
        avaliacao.atribuirNota(nota);

        turma.adicionarAvaliacao(avaliacao);
        repository.adicionarAvaliacao(avaliacao);
    }


    public List<Aluno> listarAlunos() {
        return repository.getAlunos();
    }

    public List<Professor> listarProfessores() {
        return repository.getProfessores();
    }

    public List<Curso> listarCursos() {
        return repository.getCursos();
    }

    public List<Turma> listarTurmas() {
        return repository.getTurmas();
    }

    public List<Avaliacao> listarAvaliacoes() {
        return repository.getAvaliacoes();
    }
    
    
    public void adicionarAlunoNaTurma(String codigoTurma, String matriculaAluno) {

      Turma turma = repository.buscarTurma(codigoTurma);
        Aluno aluno = repository.buscarAluno(matriculaAluno);

        if (turma == null) {
            throw new IllegalArgumentException("Turma nao encontrada");
        }

        if (aluno == null) {
            throw new IllegalArgumentException("Aluno nao encontrado");
        }

        if (turma.possuiAluno(aluno)) {
            throw new IllegalArgumentException("Aluno ja matriculado nesta turma");
        }

        turma.adicionarAluno(aluno);
    }

    public void removerAlunoDaTurma(String codigoTurma, String matriculaAluno) {

        Turma turma = repository.buscarTurma(codigoTurma);
        Aluno aluno = repository.buscarAluno(matriculaAluno);

        if (turma == null) {
            throw new IllegalArgumentException("Turma nao encontrada");
        }

        if (aluno == null || !turma.possuiAluno(aluno)) {
            throw new IllegalArgumentException("Aluno nao encontrado nesta turma");
        }
        turma.removerAluno(aluno);
}

    
}
