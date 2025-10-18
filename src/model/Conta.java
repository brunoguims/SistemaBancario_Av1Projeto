package model;

public abstract class Conta {
    private int numero;
    private String agencia;
    private String nomeCliente;
    private double saldo;

    public Conta(int numero, String agencia, String nomeCliente) {
        this.numero = numero;
        this.agencia = agencia;
        this.nomeCliente = nomeCliente;
        this.saldo = 0.0;
    }

    public int getNumero() { return numero; }
    public String getAgencia() { return agencia; }
    public String getNomeCliente() { return nomeCliente; }
    public double getSaldo() { return saldo; }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public void mostrarSaldo() {
        System.out.println("Saldo da conta " + numero + ": R$" + saldo);
    }

    protected void alterarSaldo(double valor) {
        saldo += valor;
    }

    public abstract boolean sacar(double valor);
}
