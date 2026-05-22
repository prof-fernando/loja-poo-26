package modelo.frete;

public class Transportadora implements  IFrete {


    public String getNome() {
        return "Jadlog";
    }

    public double calcularFrete(double valorVenda) {
        // custo sempre fixo
        return 13;
    }
}
