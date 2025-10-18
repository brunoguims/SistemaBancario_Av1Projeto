package model;

public class ContaCorrente extends Conta implements Tributavel {
    public ContaCorrente(int numero, String agencia, String nomeCliente) {
        super(numero, agencia, nomeCliente);
    }

    @Override
    public boolean sacar(double valor) {
        if (getSaldo() + 100 >= valor) {
            alterarSaldo(-valor);
            return true;
        }
        return false;
    }

    @Override
    public double calcularImposto() {
        return getSaldo() * 0.01; // 1% de imposto
    }
}
