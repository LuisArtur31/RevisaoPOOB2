package Questao1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Departamento> deptos = new ArrayList<>();
        int opc = -1;

        do {
            System.out.print("\nEscolha uma opção:\n 1 - Cadastrar novo departamento\n 2 - Cadastrar novo funcionário\n 3 - Aplicar aumento a um departamento\n 4 - Listar funcionários de um departamento\n 5 - Listar todos os departamentos\n 6 - Exibir folha de pagamento\n 0 - Sair\n Opção: ");

            try {
                opc = Integer.parseInt(scanner.nextLine().trim());

                if (opc == 1) {
                    System.out.print("Código: ");
                    String cod = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Sigla: ");
                    String sigla = scanner.nextLine();
                    deptos.add(new Departamento(cod, nome, sigla));
                }
                else if (opc == 2) {
                    Departamento departamento = buscarSigla(deptos, scanner);
                    System.out.print("Matrícula: ");
                    String matricula = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Salário Base: ");
                    double salbase = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                    System.out.print("Escolha o cargo: 1-Gerente | 2-Assistente | 3-Estagiário: ");
                    int cargo = Integer.parseInt(scanner.nextLine().trim());

                    Funcionario funcionario = switch (cargo) {
                        case 1 -> new Gerente(matricula, nome, salbase);
                        case 2 -> new AssistenteAdmin(matricula, nome, salbase);
                        case 3 -> new Estagiario(matricula, nome, salbase);
                        default -> throw new ValorInvalidoException("Cargo inválido");
                    };
                    departamento.cadastrarFuncionario(funcionario);
                }
                else if (opc == 3) {
                    Departamento departamento = buscarSigla(deptos, scanner);
                    System.out.print("Aumento(%): ");
                    double percentual = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                    departamento.AplicarAumentotoall(percentual);
                }
                else if (opc == 4) {
                    Departamento departamento = buscarSigla(deptos, scanner);
                    departamento.listarFuncionarios();
                }
                else if (opc == 5) {
                    for (Departamento departamento : deptos) {
                        System.out.println(departamento.listarDptos());
                    }
                }
                else if (opc == 6) {
                    double total = 0;
                    for (Departamento departamento : deptos) {
                        departamento.exibirFolha();
                        total += departamento.calcularFolha();
                    }
                    System.out.printf("Total: R$ ", total);
                }
                else if (opc != 0) {
                    System.out.println("Opção inválida.");
                }

            } catch (DepartamentoNaoEncontradoException | ValorInvalidoException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido.");
            }

        } while (opc != 0);
    }

    private static Departamento buscarSigla(List<Departamento> deptos, Scanner scanner)
            throws DepartamentoNaoEncontradoException {
        System.out.print("Sigla: ");
        String sigla = scanner.nextLine().trim();
        for (Departamento departamento : deptos) {
            if (departamento.getSigla().equalsIgnoreCase(sigla)) {
                return departamento;
            }
        }
        throw new DepartamentoNaoEncontradoException("Departamento não encontrado.");
    }
}