package Questao2;

public abstract class Pagamento {
    private String codTransacao;
    private double valorCompra;
    private String dataPag;

    public Pagamento(String codTransacao, double valorCompra, String dataPag) throws ValorInvalidoException {
        if (valorCompra <= 0) {
            throw new ValorInvalidoException("O valor da compra deve ser maior que 0");
        }
        this.codTransacao = codTransacao;
        this.valorCompra = valorCompra;
        this.dataPag = dataPag;
    }
    public abstract double calcularValorFinal();

    public String getCodTransacao() {
        return codTransacao;
    }

    public void setCodTransacao(String codTransacao) {
        this.codTransacao = codTransacao;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public String getDataPag() {
        return dataPag;
    }

    public void setDataPag(String dataPag) {
        this.dataPag = dataPag;
    }
}
