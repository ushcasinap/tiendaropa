package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.Marca;

public interface IMarcaCasoUso {
	Marca guardar(Marca marca);
	Marca buscarId(int idMarca);
	List<Marca> listarTodos();
	Marca actualizar(int idMarca, Marca marca);
	void eliminar(int idMarca);

}
