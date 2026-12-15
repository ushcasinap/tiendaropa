package com.uisrael.tiendaropa.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.VariantePrenda;

public interface IVariantePrendaRepositorio {

	VariantePrenda guardar(VariantePrenda variantePrenda);
	Optional<VariantePrenda> buscarId(int idVariante);
	List<VariantePrenda> listarTodos();
	void eliminar(int idVariante);

}
