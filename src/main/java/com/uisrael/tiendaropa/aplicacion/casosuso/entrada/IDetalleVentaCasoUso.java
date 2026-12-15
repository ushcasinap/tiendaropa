package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.DetalleVenta;

public interface IDetalleVentaCasoUso {
	DetalleVenta guardar(DetalleVenta detalleVenta);
	DetalleVenta buscarId(int idDetalleVenta);
	List<DetalleVenta> listarTodos();
	DetalleVenta actualizar(int idDetalleVenta, DetalleVenta detalleVenta);
	void eliminar(int idDetalleVenta);

}
