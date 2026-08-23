package br.com.joel.controller;

import br.com.joel.entity.Cliente;
import br.com.joel.repository.ClienteRepository;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;

@Named
@ViewScoped
public class ClienteController implements Serializable {

    private Cliente cliente = new Cliente();

    private final ClienteRepository repository =
            new ClienteRepository();

    public void cadastrar() {

        repository.salvar(cliente);

        cliente = new Cliente();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}