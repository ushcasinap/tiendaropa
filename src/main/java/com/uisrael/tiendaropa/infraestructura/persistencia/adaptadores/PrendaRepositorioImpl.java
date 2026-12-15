package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Prenda;
import com.uisrael.tiendaropa.dominio.repositorios.IPrendaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.PrendaEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IPrendaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IPrendaJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class PrendaRepositorioImpl implements IPrendaRepositorio {
	private final IPrendaJpaRepositorio jpaRepositorio;
	private final IPrendaEntityPojoMapper entityMapper;

	// constructor
	public PrendaRepositorioImpl(IPrendaJpaRepositorio jpaRepositorio, IPrendaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Prenda guardar(Prenda prenda) {
		PrendaEntity entity = entityMapper.toEntity(prenda);
		PrendaEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Prenda> buscarId(int idPrenda) {
		return jpaRepositorio.findById(idPrenda).map(entityMapper::toDominio);
	}

	@Override
	public List<Prenda> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idPrenda) {
		jpaRepositorio.deleteById(idPrenda);
	}

}
