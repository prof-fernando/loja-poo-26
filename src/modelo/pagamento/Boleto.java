package modelo.pagamento;

public class Boleto extends FormaPagamento {

    public Boleto() {
        super("Boleto");
    }


    public double getValorAdicional() {
        return 2.50;
    }

    public double getTaxa() {
        return 0;
    }
}
