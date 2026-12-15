package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Pedido;

public interface IPedidoRepositorio {

	Pedido guardar(Pedido pedido);
	Optional<Pedido> buscarId(int idPedido);
	List<Pedido> listarTodos();
	void eliminar(int idPedido);

}
