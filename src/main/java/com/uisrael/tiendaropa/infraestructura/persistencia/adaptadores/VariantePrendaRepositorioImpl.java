package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.VariantePrenda;
import com.uisrael.tiendaropa.dominio.repositorios.IVariantePrendaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.VariantePrendaEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IVariantePrendaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IVariantePrendaJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class VariantePrendaRepositorioImpl implements IVariantePrendaRepositorio {
	private final IVariantePrendaJpaRepositorio jpaRepositorio;
	private final IVariantePrendaEntityPojoMapper entityMapper;

	// constructor
	public VariantePrendaRepositorioImpl(IVariantePrendaJpaRepositorio jpaRepositorio, IVariantePrendaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public VariantePrenda guardar(VariantePrenda variantePrenda) {
		VariantePrendaEntity entity = entityMapper.toEntity(variantePrenda);
		VariantePrendaEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<VariantePrenda> buscarId(int idVariante) {
		return jpaRepositorio.findById(idVariante).map(entityMapper::toDominio);
	}

	@Override
	public List<VariantePrenda> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idVariante) {
		jpaRepositorio.deleteById(idVariante);
	}

}
