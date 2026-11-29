package Questao1;

public class Gerente extends Funcionario {
    public Gerente(String matricula, String nome, double salbase) throws ValorInvalidoException {
        super(matricula, nome, salbase);
    }
    @Override
    public double calcularSalario() {
        return getSalbase() * 1.20;
    }
}
