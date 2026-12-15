package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Venta;

public interface IVentaRepositorio {

	Venta guardar(Venta venta);
	Optional<Venta> buscarId(int idVenta);
	List<Venta> listarTodos();
	void eliminar(int idVenta);
 
}
