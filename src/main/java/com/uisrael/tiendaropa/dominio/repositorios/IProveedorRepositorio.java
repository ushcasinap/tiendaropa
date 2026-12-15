package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Proveedor;

public interface IProveedorRepositorio {

	Proveedor guardar(Proveedor proveedor);
	Optional<Proveedor> buscarId(int idProveedor);
	List<Proveedor> listarTodos();
	void eliminar(int idProveedor);
 
}
