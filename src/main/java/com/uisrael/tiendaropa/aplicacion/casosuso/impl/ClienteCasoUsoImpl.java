package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IClienteCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.Cliente;
import com.uisrael.tiendaropa.dominio.repositorios.IClienteRepositorio;

public class ClienteCasoUsoImpl implements IClienteCasoUso {
	private final IClienteRepositorio repositorio;

	public ClienteCasoUsoImpl(IClienteRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		return repositorio.guardar(cliente);
	}

	@Override
	public Cliente buscarId(int idCliente) {
		return repositorio.buscarId(idCliente).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<Cliente> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public Cliente actualizar(int idCliente, Cliente cliente) {
		buscarId(idCliente); // si no existe lanza "no encontrado"
		cliente.setIdCliente(idCliente);
		return repositorio.guardar(cliente);
	}

	@Override
	public void eliminar(int idCliente) {
		repositorio.eliminar(idCliente);
	}

}
