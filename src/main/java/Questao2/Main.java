package Questao2;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) throws ValorInvalidoException, ClienteDuplicadoException, CpfInvalidoException {
        List<Cliente> clientes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opc;

        do {
            System.out.print("Escolha uma opcção: \n 1 - Cadastrar cliente \n 2 - Registrar novo pagamento \n 3 - Listar pagamentos de cliente \n 4 - Exibir cliente com maior volume de compras \n 0 - Sair");
            opc = scanner.nextInt();

            if (opc == 1) {
                System.out.println("CPF: ");
                String cpf = scanner.nextLine();
                if (buscarCpf(clientes, cpf) != null) {
                    throw new ClienteDuplicadoException("Já existe um cliente cadastrado com este CPF.");
                }
                System.out.println("Nome: ");
                String nome = scanner.nextLine();

                clientes.add(new Cliente(cpf, nome));
                System.out.println("Cliente cadastrado com sucesso!");
            }

            else if (opc == 2) {
               System.out.println("CPF: ");
               String cpf = scanner.nextLine();
               Cliente cliente = buscarCpf(clientes, cpf);
               if(cliente == null) {
                   System.out.print("Cliente não encontrado");
                   break;
               }
                System.out.println("Código da transação: ");
                String codTransacao = scanner.nextLine();
                System.out.println("Valor da compra: ");
                double valorCompra = scanner.nextDouble();
                System.out.println("Data do pagamento (dd/mm/aaaa): ");
                String dataPag = scanner.nextLine();
                Pagamento pagamento = null;

                System.out.println("Forma de pagamento: 1-Cartão | 2-PIX | 3-Boleto");
                int tipo = scanner.nextInt();

                if (tipo == 1) {
                    System.out.print("Parcelas: ");
                    int parcelas = scanner.nextInt();
                    pagamento = new PagamentoCartao(codTransacao, valorCompra, dataPag, parcelas);

                }
                else if (tipo == 2) {
                    pagamento = new PagamentoPix(codTransacao, valorCompra, dataPag);
                }
                else if (tipo == 3) {
                    System.out.print("Dias para vencimento: ");
                    int diasVen = scanner.nextInt();
                    pagamento = new PagamentoBoleto(codTransacao, valorCompra, dataPag, diasVen);
                }
                cliente.novoPagamento(pagamento);
            }
            else if (opc == 3) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                Cliente cliente = buscarNome(clientes, nome);

                if (cliente == null) {
                    System.out.print("Cliente não encontrado");
                }
                else {
                    cliente.listarPagamentos();
                }
            }
            else if (opc == 4) {
                if (clientes.isEmpty()) {
                    System.out.print("Nenhum cliente cadastrado");
                    break;
                }
                Cliente maiorCliente = clientes.get(0);
                for (Cliente cliente : clientes) {
                    if (cliente.calcularVolC() > maiorCliente.calcularVolC()) {
                        maiorCliente = cliente;
                    }
                }
                System.out.printf(maiorCliente.getNome(), maiorCliente.getCpf(), maiorCliente.calcularVolC());
            }
        }while (opc != 0);
    }
    private static Cliente buscarCpf(List<Cliente> clientes, String cpf) {
        String cpfLimpo = cpf.replaceAll("\\D", "");
        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpfLimpo)) {
                return cliente;
            }
        }
        return null;
    }

    private static Cliente buscarNome(List<Cliente> clientes, String nome) {
        for (Cliente cliente : clientes) {
            if (cliente.getNome().equalsIgnoreCase(nome)) {
                return cliente;
            }
        }
        return null;
    }
}
