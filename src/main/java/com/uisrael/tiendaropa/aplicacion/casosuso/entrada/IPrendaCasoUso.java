package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.Prenda;

public interface IPrendaCasoUso {
	Prenda guardar(Prenda prenda);
	Prenda buscarId(int idPrenda);
	List<Prenda> listarTodos();
	Prenda actualizar(int idPrenda, Prenda prenda);
	void eliminar(int idPrenda);

}
