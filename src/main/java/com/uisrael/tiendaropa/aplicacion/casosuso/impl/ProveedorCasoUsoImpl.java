package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IProveedorCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.Proveedor;
import com.uisrael.tiendaropa.dominio.repositorios.IProveedorRepositorio;

public class ProveedorCasoUsoImpl implements IProveedorCasoUso {
	private final IProveedorRepositorio repositorio;

	public ProveedorCasoUsoImpl(IProveedorRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Proveedor guardar(Proveedor proveedor) {
		return repositorio.guardar(proveedor);
	}

	@Override
	public Proveedor buscarId(int idProveedor) {
		return repositorio.buscarId(idProveedor).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<Proveedor> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public Proveedor actualizar(int idProveedor, Proveedor proveedor) {
		buscarId(idProveedor); // si no existe lanza "no encontrado"
		proveedor.setIdProveedor(idProveedor);
		return repositorio.guardar(proveedor);
	}

	@Override
	public void eliminar(int idProveedor) {
		repositorio.eliminar(idProveedor);
	}

}
