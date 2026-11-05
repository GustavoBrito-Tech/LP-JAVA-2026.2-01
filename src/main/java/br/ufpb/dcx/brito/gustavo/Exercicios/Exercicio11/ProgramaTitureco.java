package br.ufpb.dcx.brito.gustavo.Exercicios.Exercicio11;

import java.util.List;
import java.util.Scanner;

public class ProgramaTitureco {
    public static void main(String[] args) {
        TiturecoInterface sistema = new TiturecoList();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- MENU TITURECO ---");
            System.out.println("1 - Cadastrar Atrativo");
            System.out.println("2 - Pesquisar Atrativos da Cidade");
            System.out.println("3 - Listar Todos os Atrativos");
            System.out.println("4 - Apagar Atrativo");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Digite um número válido: ");
                scanner.next();
            }
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("O atrativo é uma praia? (s/n): ");
                String ehPraia = scanner.nextLine().trim().toLowerCase();

                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Cidade: ");
                String cidade = scanner.nextLine();
                System.out.print("Estado: ");
                String estado = scanner.nextLine();

                if (ehPraia.equals("s")) {
                    System.out.println("1 - " + Praia.TIPO_SURF);
                    System.out.println("2 - " + Praia.TIPO_BANHO);
                    System.out.println("3 - " + Praia.TIPO_FAMILIA);
                    System.out.println("4 - " + Praia.TIPO_DESERTA);
                    System.out.print("Escolha o tipo da praia: ");

                    int tipoOpcao = scanner.nextInt();
                    scanner.nextLine();
                    String tipo = Praia.TIPO_BANHO;

                    if (tipoOpcao == 1) {
                        tipo = Praia.TIPO_SURF;
                    } else if (tipoOpcao == 2) {
                        tipo = Praia.TIPO_BANHO;
                    } else if (tipoOpcao == 3) {
                        tipo = Praia.TIPO_FAMILIA;
                    } else if (tipoOpcao == 4) {
                        tipo = Praia.TIPO_DESERTA;
                    }

                    System.out.print("Possui barracas? (true/false): ");
                    boolean barracas = scanner.nextBoolean();
                    scanner.nextLine();

                    Praia praia = new Praia(nome, cidade, estado, tipo, barracas);
                    if (sistema.cadastrarAtrativo(praia)) {
                        System.out.println("Praia cadastrada com sucesso!");
                    } else {
                        System.out.println("Erro: Atributo já cadastrado.");
                    }
                } else {
                    AtrativoTuristico atrativo = new AtrativoTuristico(nome, cidade, estado);
                    if (sistema.cadastrarAtrativo(atrativo)) {
                        System.out.println("Atrativo cadastrado com sucesso!");
                    } else {
                        System.out.println("Erro: Atributo já cadastrado.");
                    }
                }

            } else if (opcao == 2) {
                System.out.print("Nome da cidade: ");
                String cidadeBusca = scanner.nextLine();
                List<AtrativoTuristico> encontrados = sistema.pesquisarAtrativosDaCidade(cidadeBusca);

                if (encontrados.isEmpty()) {
                    System.out.println("Nenhum atrativo encontrado.");
                } else {
                    for (AtrativoTuristico a : encontrados) {
                        System.out.println(a);
                    }
                }

            } else if (opcao == 3) {
                List<AtrativoTuristico> todos = sistema.listarTodosAtrativos();
                if (todos.isEmpty()) {
                    System.out.println("Nenhum atrativo cadastrado.");
                } else {
                    for (AtrativoTuristico a : todos) {
                        System.out.println(a);
                    }
                }

            } else if (opcao == 4) {
                System.out.print("Nome: ");
                String nomeRem = scanner.nextLine();
                System.out.print("Cidade: ");
                String cidadeRem = scanner.nextLine();
                System.out.print("Estado: ");
                String estadoRem = scanner.nextLine();

                if (sistema.apagarAtrativo(nomeRem, cidadeRem, estadoRem)) {
                    System.out.println("Atrativo apagado com sucesso!");
                } else {
                    System.out.println("Atrativo não encontrado.");
                }

            } else if (opcao == 5) {
                System.out.println("Saindo...");

            } else {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 5);

        scanner.close();
    }
} .