package main;

import dao.PessoaDAO;
import model.Pessoa;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static PessoaDAO pessoaDAO = new PessoaDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();
            executarOpcao(opcao);
        } while (opcao != 0);

        scanner.close();
        System.out.println("Programa encerrado!");
    }

    private static void exibirMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1 - Listar");
        System.out.println("2 - Inserir");
        System.out.println("3 - Excluir");
        System.out.println("4 - Atualizar");
        System.out.println("0 - Sair");
        System.out.print("Digite a opção: ");
    }

    private static int lerOpcao() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("Opção inválida!");
            return -1;
        }
    }

    private static void executarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                listar();
                break;
            case 2:
                inserir();
                break;
            case 3:
                excluir();
                break;
            case 4:
                atualizar();
                break;
            case 0:
                System.out.println("Saindo...");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private static void listar() {
        System.out.println("\n===== LISTANDO PESSOAS =====");
        List<Pessoa> pessoas = pessoaDAO.listar();

        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa encontrada!");
        } else {
            for (Pessoa p : pessoas) {
                System.out.println(p);
            }
        }
    }

    private static void inserir() {
        System.out.println("\n===== INSERINDO PESSOA =====");
        System.out.print("Digite o nome: ");
        String nome = scanner.next();
        scanner.nextLine();

        System.out.print("Digite a idade: ");
        int idade = lerIdade();

        Pessoa p = new Pessoa(nome, idade);
        pessoaDAO.inserir(p);
    }

    private static void excluir() {
        System.out.println("\n===== EXCLUINDO PESSOA =====");
        System.out.print("Digite o ID da pessoa: ");
        int id = lerIdade();

        pessoaDAO.excluir(id);
    }

    private static void atualizar() {
        System.out.println("\n===== ATUALIZANDO PESSOA =====");
        System.out.print("Digite o ID da pessoa: ");
        int id = lerIdade();

        System.out.print("Digite o novo nome: ");
        String nome = scanner.next();
        scanner.nextLine();

        System.out.print("Digite a nova idade: ");
        int idade = lerIdade();

        Pessoa p = new Pessoa(id, nome, idade);
        pessoaDAO.atualizar(p);
    }

    private static int lerIdade() {
        try {
            int valor = scanner.nextInt();
            scanner.nextLine();
            return valor;
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("Entrada inválida!");
            return -1;
        }
    }
}