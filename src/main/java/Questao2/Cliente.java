package Questao2;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String cpf;
    private String nome;
    private  List<Pagamento> pagamentos;

    public Cliente(String cpf, String nome) throws CpfInvalidoException {
        String Fcpf = cpf.replaceAll("\\D","");
        if (Fcpf.length() != 11) {
            throw new CpfInvalidoException("CPF inválido!");
        }
        this.cpf = Fcpf;
        this.nome = nome;
        this.pagamentos = new ArrayList<>();
    }
    public void novoPagamento(Pagamento pags) {
        pagamentos.add(pags);
    }
    public double calcularVolC() {
        double total = 0;
        for (Pagamento pags : pagamentos) {
            total += pags.calcularValorFinal();
        }
        return total;
    }
    public void listarPagamentos() {
        if (pagamentos.isEmpty()) {
            System.out.print("Nenhum pagamento encontrado.");
            return;
        }
        for (Pagamento pags : pagamentos) {
            System.out.print(pags);
        }
        System.out.printf("Volume de compras: R$ %.2f%n", calcularVolC());
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Pagamento> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<Pagamento> pagamentos) {
        this.pagamentos = pagamentos;
    }
}
