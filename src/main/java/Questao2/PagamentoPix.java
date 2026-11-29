package Questao2;

public class PagamentoPix extends Pagamento{
    public PagamentoPix(String codTransacao, double valorCompra, String dataPag) throws ValorInvalidoException {
        super(codTransacao, valorCompra, dataPag);
    }

    @Override
    public double calcularValorFinal() {
        if(getValorCompra() <= 500.00) {
            return getValorCompra() * 0.97;
        } else {
            return getValorCompra() * 0.95;
        }
    }
}
