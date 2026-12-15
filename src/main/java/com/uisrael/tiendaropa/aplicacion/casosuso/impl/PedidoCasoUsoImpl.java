package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IPedidoCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.Pedido;
import com.uisrael.tiendaropa.dominio.repositorios.IPedidoRepositorio;

public class PedidoCasoUsoImpl implements IPedidoCasoUso {
	private final IPedidoRepositorio repositorio;

	public PedidoCasoUsoImpl(IPedidoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Pedido guardar(Pedido pedido) {
		return repositorio.guardar(pedido);
	}

	@Override
	public Pedido buscarId(int idPedido) {
		return repositorio.buscarId(idPedido).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<Pedido> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public Pedido actualizar(int idPedido, Pedido pedido) {
		buscarId(idPedido); // si no existe lanza "no encontrado"
		pedido.setIdPedido(idPedido);
		return repositorio.guardar(pedido);
	}

	@Override
	public void eliminar(int idPedido) {
		repositorio.eliminar(idPedido);
	}

}
