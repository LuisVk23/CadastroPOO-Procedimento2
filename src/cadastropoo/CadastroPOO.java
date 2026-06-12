package cadastropoo;

import java.util.Scanner;
import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

public class CadastroPOO {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PessoaFisicaRepo repoPF = new PessoaFisicaRepo();
        PessoaJuridicaRepo repoPJ = new PessoaJuridicaRepo();

        int opcao;

        do {

            System.out.println("\n====================================");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo Id");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("====================================");

            System.out.print("Opcao: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {

                case 1: {

                    System.out.println("\nF - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = sc.nextLine().toUpperCase();

                    System.out.print("Digite o id da pessoa: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.println("Insira os dados...");

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    if (tipo.equals("F")) {

                        System.out.print("CPF: ");
                        String cpf = sc.nextLine();

                        System.out.print("Idade: ");
                        int idade = Integer.parseInt(sc.nextLine());

                        repoPF.inserir(
                                new PessoaFisica(id, nome, cpf, idade));

                    } else {

                        System.out.print("CNPJ: ");
                        String cnpj = sc.nextLine();

                        repoPJ.inserir(
                                new PessoaJuridica(id, nome, cnpj));
                    }

                    System.out.println("Pessoa cadastrada com sucesso.");
                    break;
                }

                case 2: {

                    System.out.println("\nF - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = sc.nextLine().toUpperCase();

                    System.out.print("Digite o id da pessoa: ");
                    int id = Integer.parseInt(sc.nextLine());

                    if (tipo.equals("F")) {

                        PessoaFisica pf = repoPF.obter(id);

                        if (pf != null) {

                            System.out.println("Dados atuais:");
                            pf.exibir();

                            System.out.print("Novo Nome: ");
                            String nome = sc.nextLine();

                            System.out.print("Novo CPF: ");
                            String cpf = sc.nextLine();

                            System.out.print("Nova Idade: ");
                            int idade = Integer.parseInt(sc.nextLine());

                            repoPF.alterar(
                                    new PessoaFisica(
                                            id,
                                            nome,
                                            cpf,
                                            idade));

                            System.out.println("Alteracao realizada.");
                        } else {
                            System.out.println("Pessoa nao encontrada.");
                        }

                    } else {

                        PessoaJuridica pj = repoPJ.obter(id);

                        if (pj != null) {

                            System.out.println("Dados atuais:");
                            pj.exibir();

                            System.out.print("Novo Nome: ");
                            String nome = sc.nextLine();

                            System.out.print("Novo CNPJ: ");
                            String cnpj = sc.nextLine();

                            repoPJ.alterar(
                                    new PessoaJuridica(
                                            id,
                                            nome,
                                            cnpj));

                            System.out.println("Alteracao realizada.");
                        } else {
                            System.out.println("Pessoa nao encontrada.");
                        }
                    }

                    break;
                }

                case 3: {

                    System.out.println("\nF - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = sc.nextLine().toUpperCase();

                    System.out.print("Digite o id da pessoa: ");
                    int id = Integer.parseInt(sc.nextLine());

                    if (tipo.equals("F")) {
                        repoPF.excluir(id);
                    } else {
                        repoPJ.excluir(id);
                    }

                    System.out.println("Registro excluido.");
                    break;
                }

                case 4: {

                    System.out.println("\nF - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = sc.nextLine().toUpperCase();

                    System.out.print("Digite o id da pessoa: ");
                    int id = Integer.parseInt(sc.nextLine());

                    if (tipo.equals("F")) {

                        PessoaFisica pf = repoPF.obter(id);

                        if (pf != null) {
                            pf.exibir();
                        } else {
                            System.out.println("Pessoa nao encontrada.");
                        }

                    } else {

                        PessoaJuridica pj = repoPJ.obter(id);

                        if (pj != null) {
                            pj.exibir();
                        } else {
                            System.out.println("Pessoa nao encontrada.");
                        }
                    }

                    break;
                }

                case 5: {

                    System.out.println("\nF - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = sc.nextLine().toUpperCase();

                    if (tipo.equals("F")) {

                        for (PessoaFisica pf : repoPF.obterTodos()) {
                            pf.exibir();
                            System.out.println("--------------------");
                        }

                    } else {

                        for (PessoaJuridica pj : repoPJ.obterTodos()) {
                            pj.exibir();
                            System.out.println("--------------------");
                        }
                    }

                    break;
                }

                case 6: {

                    try {

                        System.out.print("Prefixo dos arquivos: ");
                        String prefixo = sc.nextLine();

                        repoPF.persistir(prefixo + ".fisica.bin");
                        repoPJ.persistir(prefixo + ".juridica.bin");

                        System.out.println("Dados persistidos com sucesso.");

                    } catch (Exception e) {

                        System.out.println("Erro ao salvar dados.");
                    }

                    break;
                }

                case 7: {

                    try {

                        System.out.print("Prefixo dos arquivos: ");
                        String prefixo = sc.nextLine();

                        repoPF.recuperar(prefixo + ".fisica.bin");
                        repoPJ.recuperar(prefixo + ".juridica.bin");

                        System.out.println("Dados recuperados com sucesso.");

                    } catch (Exception e) {

                        System.out.println("Erro ao recuperar dados.");
                    }

                    break;
                }

                case 0:

                    System.out.println("Programa finalizado.");
                    break;

                default:

                    System.out.println("Opcao invalida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}