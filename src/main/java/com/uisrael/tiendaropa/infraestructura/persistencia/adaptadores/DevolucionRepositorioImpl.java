package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Devolucion;
import com.uisrael.tiendaropa.dominio.repositorios.IDevolucionRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.DevolucionEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IDevolucionEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IDevolucionJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class DevolucionRepositorioImpl implements IDevolucionRepositorio {
	private final IDevolucionJpaRepositorio jpaRepositorio;
	private final IDevolucionEntityPojoMapper entityMapper;

	// constructor
	public DevolucionRepositorioImpl(IDevolucionJpaRepositorio jpaRepositorio, IDevolucionEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Devolucion guardar(Devolucion devolucion) {
		DevolucionEntity entity = entityMapper.toEntity(devolucion);
		DevolucionEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Devolucion> buscarId(int idDevolucion) {
		return jpaRepositorio.findById(idDevolucion).map(entityMapper::toDominio);
	}

	@Override
	public List<Devolucion> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idDevolucion) {
		jpaRepositorio.deleteById(idDevolucion);
	}

}
