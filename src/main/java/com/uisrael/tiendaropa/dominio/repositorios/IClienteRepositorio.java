package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Cliente;

public interface IClienteRepositorio {

	Cliente guardar(Cliente cliente);
	Optional<Cliente> buscarId(int idCliente);
	List<Cliente> listarTodos();
	void eliminar(int idCliente);

}
