package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.Categoria;

public interface ICategoriaCasoUso {
	Categoria guardar(Categoria categoria);
	Categoria buscarId(int idCategoria);
	List<Categoria> listarTodos();
	Categoria actualizar(int idCategoria, Categoria categoria);
	void eliminar(int idCategoria);

}
