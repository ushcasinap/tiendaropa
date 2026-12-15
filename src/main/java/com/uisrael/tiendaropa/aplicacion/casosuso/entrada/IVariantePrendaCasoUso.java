package com.uisrael.tiendaropa.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.tiendaropa.dominio.entidades.VariantePrenda;

public interface IVariantePrendaCasoUso {
	VariantePrenda guardar(VariantePrenda variantePrenda);
	VariantePrenda buscarId(int idVariante);
	List<VariantePrenda> listarTodos();
	VariantePrenda actualizar(int idVariante, VariantePrenda variantePrenda);
	void eliminar(int idVariante);

}
