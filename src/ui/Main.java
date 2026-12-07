
package ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.*;
import repository.SistemaRepository;
import service.SistemaService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        SistemaRepository repository = new SistemaRepository();
        SistemaService service = new SistemaService(repository);

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE GESTAO EDUCACIONAL =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Cadastrar professor");
            System.out.println("3 - Cadastrar curso");
            System.out.println("4 - Criar turma");
            System.out.println("5 - Matricular aluno em turma");
            System.out.println("6 - Registrar avaliacao");
            System.out.println("7 - Gerar relatorios gerais");
            System.out.println("8 - Listar turmas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:
                        System.out.print("Nome do aluno: ");
                        String nomeAluno = scanner.nextLine();

                        System.out.print("Matricula: ");
                        String matricula = scanner.nextLine();

                        System.out.print("Curso: ");
                        String cursoAluno = scanner.nextLine();

                        System.out.print("Login: ");
                        String loginAluno = scanner.nextLine();

                        System.out.print("Senha: ");
                        String senhaAluno = scanner.nextLine();

                        Aluno aluno = new Aluno(nomeAluno, matricula,
                                cursoAluno, loginAluno, senhaAluno);

                        service.cadastrarAluno(aluno);
                        System.out.println("Aluno cadastrado com sucesso!");
                        break;

                    case 2:
                        System.out.print("Nome do professor: ");
                        String nomeProfessor = scanner.nextLine();

                        System.out.print("Especialidade: ");
                        String especialidade = scanner.nextLine();

                        System.out.print("Registro: ");
                        String registro = scanner.nextLine();

                        System.out.print("Login: ");
                        String loginProfessor = scanner.nextLine();

                        System.out.print("Senha: ");
                        String senhaProfessor = scanner.nextLine();

                        Professor professor = new Professor(nomeProfessor,
                                especialidade, registro,
                                loginProfessor, senhaProfessor);

                        service.cadastrarProfessor(professor);
                        System.out.println("Professor cadastrado com sucesso!");
                        break;

                    case 3:
                        System.out.print("Nome do curso: ");
                        String nomeCurso = scanner.nextLine();

                        System.out.print("Codigo: ");
                        String codigoCurso = scanner.nextLine();

                        System.out.print("Carga horaria: ");
                        int cargaHoraria = Integer.parseInt(scanner.nextLine());

                        Curso curso = new Curso(nomeCurso, codigoCurso, cargaHoraria);

                        service.cadastrarCurso(curso);
                        System.out.println("Curso cadastrado com sucesso!");
                        break;

                    case 4:
                        System.out.print("Codigo da turma: ");
                        String codigoTurma = scanner.nextLine();

                        System.out.print("Registro do professor: ");
                        String registroTurma = scanner.nextLine();

                        System.out.print("Codigo do curso: ");
                        String cursoTurma = scanner.nextLine();

                        service.criarTurma(codigoTurma, registroTurma, cursoTurma);
                        System.out.println("Turma criada com sucesso!");
                        break;

                    case 5:
                        System.out.print("Codigo da turma: ");
                        String turmaMatricula = scanner.nextLine();

                        System.out.print("Matricula do aluno: ");
                        String alunoMatricula = scanner.nextLine();

                        service.adicionarAlunoNaTurma(turmaMatricula, alunoMatricula);
                        System.out.println("Aluno matriculado na turma com sucesso!");
                        break;

                    case 6:
                        System.out.print("Codigo da turma: ");
                        String turmaAvaliacao = scanner.nextLine();

                        System.out.print("Matricula do aluno: ");
                        String alunoAvaliacao = scanner.nextLine();

                        System.out.print("Descricao da avaliacao: ");
                        String descricao = scanner.nextLine();

                        System.out.print("Nota (0 a 10): ");
                        double nota = Double.parseDouble(scanner.nextLine());

                        service.registrarAvaliacao(turmaAvaliacao,
                                alunoAvaliacao, descricao, nota);

                        System.out.println("Avaliacao registrada com sucesso!");
                        break;

                    case 7:
                        List<Relatorio> relatorios = new ArrayList<>();

                        relatorios.addAll(service.listarAlunos());
                        relatorios.addAll(service.listarProfessores());
                        relatorios.addAll(service.listarCursos());

                        if (relatorios.isEmpty()) {
                            System.out.println("Nenhum registro encontrado.");
                        } else {
                            for (Relatorio relatorio : relatorios) {
                                relatorio.gerarRelatorio();
                                System.out.println("-------------------------");
                            }
                        }
                        break;

                    case 8:
                        if (service.listarTurmas().isEmpty()) {
                            System.out.println("Nenhuma turma cadastrada.");
                        } else {
                            for (Turma turma : service.listarTurmas()) {
                                turma.exibirResumo();
                                System.out.println("-------------------------");
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opcao invalida!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada numerica invalida!");
                opcao = -1;

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                opcao = -1;
            }

        } while (opcao != 0);

        scanner.close();
    }
}
