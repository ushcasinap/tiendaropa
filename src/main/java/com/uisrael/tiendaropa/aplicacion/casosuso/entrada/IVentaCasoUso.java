package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.Venta;

public interface IVentaCasoUso {
	Venta guardar(Venta venta);
	Venta buscarId(int idVenta);
	List<Venta> listarTodos();
	Venta actualizar(int idVenta, Venta venta);
	void eliminar(int idVenta);

}
