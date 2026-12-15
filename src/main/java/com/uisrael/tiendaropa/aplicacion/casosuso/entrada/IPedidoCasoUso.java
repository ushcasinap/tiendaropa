package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.Pedido;

public interface IPedidoCasoUso {
	Pedido guardar(Pedido pedido);
	Pedido buscarId(int idPedido);
	List<Pedido> listarTodos();
	Pedido actualizar(int idPedido, Pedido pedido);
	void eliminar(int idPedido);

}
