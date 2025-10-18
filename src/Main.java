import model.*;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco XPTO", "Rua Central, 123");

        Cliente cliente1 = new Cliente("João Silva", "123.456.789-00");
        ContaCorrente cc = new ContaCorrente(1001, "001", cliente1.getNome());
        ContaPoupanca cp = new ContaPoupanca(1002, "001", cliente1.getNome());

        cliente1.adicionarConta(cc);
        cliente1.adicionarConta(cp);
        banco.adicionarCliente(cliente1);

        cc.depositar(500);
        cp.depositar(300);

        cc.sacar(550); // saque com limite
        cp.sacar(350); // saque negado

        cc.mostrarSaldo();
        cp.mostrarSaldo();

        // Transferência entre contas
        if (cc.sacar(100)) {
            cp.depositar(100);
            System.out.println("Transferência realizada.");
        }

        // Imposto
        CalculadorDeImpostos calc = new CalculadorDeImpostos();
        calc.calcular(cc);


    }
}
