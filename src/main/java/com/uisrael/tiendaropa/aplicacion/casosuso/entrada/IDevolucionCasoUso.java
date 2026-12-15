package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.Devolucion;

public interface IDevolucionCasoUso {
	Devolucion guardar(Devolucion devolucion);
	Devolucion buscarId(int idDevolucion);
	List<Devolucion> listarTodos();
	Devolucion actualizar(int idDevolucion, Devolucion devolucion);
	void eliminar(int idDevolucion);

}
