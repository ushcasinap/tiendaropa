package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.DetalleVenta;

public interface IDetalleVentaRepositorio {

	DetalleVenta guardar(DetalleVenta detalleVenta);
	Optional<DetalleVenta> buscarId(int idDetalleVenta);
	List<DetalleVenta> listarTodos();
	void eliminar(int idDetalleVenta);
 
}
