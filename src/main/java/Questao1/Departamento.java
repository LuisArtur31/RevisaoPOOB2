package Questao1;
import java.util.List;
import java.util.ArrayList;

public class Departamento {
    private String cod;
    private String nome;
    private String sigla;
    private List<Funcionario> listafunc = new ArrayList<>();

    public Departamento (String cod, String nome, String sigla) {
        this.cod = cod;
        this.nome = nome;
        this.sigla = sigla;
    }
    public void cadastrarFuncionario(Funcionario funcionario) {
        listafunc.add(funcionario);
    }

    public void AplicarAumentotoall(double percentual) {
        for (Funcionario funcionario : listafunc) {
            funcionario.aplicarAumento(percentual);
        }
    }
    public double calcularFolha() {
        double total = 0;
        for (Funcionario funcionario : listafunc) {
            total += funcionario.calcularSalario();
        }
        return total;
    }
    public void listarFuncionarios() throws DepartamentoNaoEncontradoException {
        if (listafunc.isEmpty()) {
            throw new DepartamentoNaoEncontradoException("Nenhum funcionário pertence ao departamento " + sigla);
        }
        for (Funcionario funcionario : listafunc) {
            System.out.println(funcionario);
        }
    }
    public String listarDptos() {
        return String.format(nome, sigla, listafunc.size(), calcularFolha());
    }
    public void exibirFolha() {
        for (Funcionario funcionario : listafunc) {
            System.out.printf(funcionario.getNome(), sigla, funcionario.calcularSalario());
        }
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public List<Funcionario> getListafunc() {
        return listafunc;
    }
}
