package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Categoria;

public interface ICategoriaRepositorio {

	Categoria guardar(Categoria categoria);
	Optional<Categoria> buscarId(int idCategoria);
	List<Categoria> listarTodos();
	void eliminar(int idCategoria);
 
}
