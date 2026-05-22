package modelo.pagamento;

public class Pix extends  FormaPagamento {

    public Pix(){
        super("pix");
    }

    public double getTaxa() {
        return -10;
    }
}
