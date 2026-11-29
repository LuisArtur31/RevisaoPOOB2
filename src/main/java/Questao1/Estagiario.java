package Questao1;

public class Estagiario extends Funcionario{
    public Estagiario(String matricula, String nome, double salbase) throws ValorInvalidoException {
        super(matricula, nome, salbase);
    }
    @Override
    public double calcularSalario() {
        return getSalbase() * 0.60;
    }
}
