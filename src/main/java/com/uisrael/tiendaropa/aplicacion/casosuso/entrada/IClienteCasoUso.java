package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.Cliente;

public interface IClienteCasoUso {
	Cliente guardar(Cliente cliente);
	Cliente buscarId(int idCliente);
	List<Cliente> listarTodos();
	Cliente actualizar(int idCliente, Cliente cliente);
	void eliminar(int idCliente);

}
