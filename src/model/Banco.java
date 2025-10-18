package model;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private String endereco;
    private List<Cliente> clientes;

    public Banco(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.clientes = new ArrayList<>();
    }

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public List<Cliente> getClientes() {
        return clientes;
    }
}
