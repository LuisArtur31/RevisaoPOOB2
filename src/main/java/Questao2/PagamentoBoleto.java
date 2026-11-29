package Questao2;

public class PagamentoBoleto extends Pagamento{
    private int diasVen;
    public PagamentoBoleto(String codTransacao, double valorCompra, String dataPag, int diasVen) throws ValorInvalidoException {
        super(codTransacao, valorCompra, dataPag);
        this.diasVen = diasVen;
    }

    @Override
    public double calcularValorFinal() {
        if (diasVen <= 5) {
            return getValorCompra() * 0.98;
        } else if (diasVen <= 10) {
            return getValorCompra();
        } else {
            return getValorCompra() * 1.02;
        }
    }
}
