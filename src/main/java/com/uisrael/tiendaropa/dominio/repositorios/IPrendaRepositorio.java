package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Prenda;

public interface IPrendaRepositorio {

	Prenda guardar(Prenda prenda);
	Optional<Prenda> buscarId(int idPrenda);
	List<Prenda> listarTodos();
	void eliminar(int idPrenda);

}
