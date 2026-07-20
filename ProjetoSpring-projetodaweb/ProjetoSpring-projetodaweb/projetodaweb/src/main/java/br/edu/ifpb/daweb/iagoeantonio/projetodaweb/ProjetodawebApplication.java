package br.edu.ifpb.daweb.iagoeantonio.projetodaweb;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.business.service.DisciplinaService;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.business.service.EstudanteService;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Disciplina;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Estudante;

@SpringBootApplication
public class ProjetodawebApplication implements CommandLineRunner {

	@Autowired
	private EstudanteService estudanteService;

	@Autowired
	private DisciplinaService disciplinaService;

	private final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		SpringApplication.run(ProjetodawebApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		boolean running = true;
		while (running) {
			showMenu();
			int option = lerInt();

			switch (option) {
				case 1 -> criarEstudante();
				case 2 -> criarDisciplina();
				case 3 -> listarEstudantes();
				case 4 -> listarDisciplinas();
				case 5 -> deletarEstudante();
				case 6 -> deletarDisciplina();
				case 7 -> running = false;
				default -> System.out.println("Opção inválida!");
			}
		}
		System.out.println("Encerrando...");
	}

	private void showMenu() {
		System.out.println("\n===== MENU =====");
		System.out.println("1 - Criar Estudante");
		System.out.println("2 - Criar Disciplina");
		System.out.println("3 - Listar Estudantes");
		System.out.println("4 - Listar Disciplinas");
		System.out.println("5 - Deletar Estudante");
		System.out.println("6 - Deletar Disciplina");
		System.out.println("7 - Sair");
		System.out.print("Escolha: ");
	}

	private void criarEstudante() {
		System.out.print("Nome: ");
		String nome = scanner.nextLine();

		System.out.print("Matrícula: ");
		String matricula = scanner.nextLine();

		System.out.print("Curso: ");
		String curso = scanner.nextLine();

		System.out.print("Período: ");
		String periodo = scanner.nextLine();

		System.out.print("Idade: ");
		int idade = lerInt();

		Estudante estudante = new Estudante(nome, matricula, curso, periodo, idade);
		estudanteService.salvar(estudante);
		System.out.println("Estudante criado com sucesso!");
	}

	private void criarDisciplina() {
		System.out.print("Nome: ");
		String nome = scanner.nextLine();

		System.out.print("Professor: ");
		String professor = scanner.nextLine();

		System.out.print("Código: ");
		String codigo = scanner.nextLine();

		System.out.print("Turno: ");
		String turno = scanner.nextLine();

		Disciplina disciplina = new Disciplina(nome, professor, codigo, turno);
		disciplinaService.salvar(disciplina);
		System.out.println("Disciplina criada com sucesso!");
	}

	private void listarEstudantes() {
		List<Estudante> estudantes = estudanteService.listarTodos();
		if (estudantes.isEmpty()) {
			System.out.println("Nenhum estudante cadastrado.");
		}
		estudantes.forEach(System.out::println);
	}

	private void listarDisciplinas() {
		List<Disciplina> disciplinas = disciplinaService.listarTodas();
		if (disciplinas.isEmpty()) {
			System.out.println("Nenhuma disciplina cadastrada.");
		}
		disciplinas.forEach(System.out::println);
	}

	private void deletarEstudante() {
		listarEstudantes();
		System.out.print("Digite a matrícula do estudante a deletar: ");
		String matricula = scanner.nextLine();

		List<Estudante> encontrados = estudanteService.buscarPorMatricula(matricula);
		if (encontrados.isEmpty()) {
			System.out.println("Estudante não encontrado!");
			return;
		}

		estudanteService.deletar(encontrados.get(0).getId());
		System.out.println("Estudante deletado com sucesso!");
	}

	private void deletarDisciplina() {
		listarDisciplinas();
		System.out.print("Digite o código da disciplina a deletar: ");
		String codigo = scanner.nextLine();

		List<Disciplina> encontradas = disciplinaService.buscarPorCodigo(codigo);
		if (encontradas.isEmpty()) {
			System.out.println("Disciplina não encontrada!");
			return;
		}

		disciplinaService.deletar(encontradas.get(0).getId());
		System.out.println("Disciplina deletada com sucesso!");
	}

	private int lerInt() {
		while (!scanner.hasNextInt()) {
			System.out.println("Digite um número válido!");
			scanner.next();
		}
		int valor = scanner.nextInt();
		scanner.nextLine(); // limpa a quebra de linha pendente
		return valor;
	}
}