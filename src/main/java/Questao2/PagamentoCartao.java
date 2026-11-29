package Questao2;

public class PagamentoCartao extends Pagamento{
    private int parcelas;

    public PagamentoCartao(String codTrasacao, double valorCompra, String dataPag, int parcelas) throws ValorInvalidoException {
        super(codTrasacao, valorCompra, dataPag);
        this.parcelas = parcelas;

    }

    @Override
    public double calcularValorFinal() {
        if (parcelas == 1) {
            return getValorCompra();
        }
        else if (parcelas <= 6) {
            return getValorCompra() * 1.05;
        }
        else {
            return getValorCompra() * 1.10;
        }
    }
}
