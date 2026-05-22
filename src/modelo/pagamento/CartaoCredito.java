package modelo.pagamento;
//Cartão de Crédito
//        parcelamento
//acima de 3 parcelas:
//juros de 5%
public class CartaoCredito extends FormaPagamento {

    private int quantidadeParcelas;
    public CartaoCredito(int quantidadeParcelas) {
        super("Cartão de Crédito");
        this.quantidadeParcelas = quantidadeParcelas;
    }

    public double getTaxa() {
       if(this.quantidadeParcelas > 3){
           return 5;
       }
        return 0;
    }

    public int getQuantidadeParcelas() {
        return quantidadeParcelas;
    }

    public void setQuantidadeParcelas(int quantidadeParcelas) {
        this.quantidadeParcelas = quantidadeParcelas;
    }
}
