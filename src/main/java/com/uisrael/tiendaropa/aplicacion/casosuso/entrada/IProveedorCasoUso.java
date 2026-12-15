package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.Proveedor;

public interface IProveedorCasoUso {
	Proveedor guardar(Proveedor proveedor);
	Proveedor buscarId(int idProveedor);
	List<Proveedor> listarTodos();
	Proveedor actualizar(int idProveedor, Proveedor proveedor);
	void eliminar(int idProveedor);

}
