package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Devolucion;

public interface IDevolucionRepositorio {

	Devolucion guardar(Devolucion devolucion);
	Optional<Devolucion> buscarId(int idDevolucion);
	List<Devolucion> listarTodos();
	void eliminar(int idDevolucion);

}
