package model;

public class CalculadorDeImpostos {
    public void calcular(Tributavel t) {
        System.out.println("Imposto a pagar: R$" + t.calcularImposto());
    }
}
