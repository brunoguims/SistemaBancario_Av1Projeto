package model;

public class ContaPoupanca extends Conta {
    public ContaPoupanca(int numero, String agencia, String nomeCliente) {
        super(numero, agencia, nomeCliente);
    }

    @Override
    public boolean sacar(double valor) {
        if (getSaldo() >= valor) {
            alterarSaldo(-valor);
            return true;
        }
        return false;
    }
}
