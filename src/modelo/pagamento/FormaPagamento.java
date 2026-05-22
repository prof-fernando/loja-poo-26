package modelo.pagamento;

public abstract  class FormaPagamento {

    private String nome;

    public FormaPagamento(String nome) {
        this.nome = nome;
    }
    public double processarPagamento(double valorVenda){
       // todo  implementar no futuro
       return 0;
    }
    public double getValorAdicional(){
        return 0;
    }

    public abstract double getTaxa();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
