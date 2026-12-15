package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Marca;

public interface IMarcaRepositorio {

	Marca guardar(Marca marca);
	Optional<Marca> buscarId(int idMarca);
	List<Marca> listarTodos();
	void eliminar(int idMarca);

}
