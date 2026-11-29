package Questao1;

public class AssistenteAdmin extends Funcionario{
    public AssistenteAdmin(String matricula, String nome, double salbase) throws ValorInvalidoException {
        super(matricula, nome, salbase);
    }
    @Override
    public double calcularSalario() {
        return getSalbase() * 1.05;
    }
}
