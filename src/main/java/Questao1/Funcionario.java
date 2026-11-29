package Questao1;

public abstract class Funcionario{
    private String matricula;
    private String nome;
    private double salbase;

    public Funcionario(String matricula, String nome, double salbase) throws ValorInvalidoException {
        if (salbase < 0) {
            throw new ValorInvalidoException("O salário não pode ser menor que zero.");
        }
        this.matricula = matricula;
        this.nome = nome;
        this.salbase = salbase;
    }
    public double aplicarAumento(double percentual) {
        return salbase;
    }

    public abstract double calcularSalario();

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalbase() {
        return salbase;
    }

    public void setSalbase(double salbase) {
        this.salbase = salbase;
    }
}
