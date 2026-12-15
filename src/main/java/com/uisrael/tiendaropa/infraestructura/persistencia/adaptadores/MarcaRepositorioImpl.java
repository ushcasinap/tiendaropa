package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Marca;
import com.uisrael.tiendaropa.dominio.repositorios.IMarcaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.MarcaEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IMarcaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IMarcaJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class MarcaRepositorioImpl implements IMarcaRepositorio {
	private final IMarcaJpaRepositorio jpaRepositorio;
	private final IMarcaEntityPojoMapper entityMapper;

	// constructor
	public MarcaRepositorioImpl(IMarcaJpaRepositorio jpaRepositorio, IMarcaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Marca guardar(Marca marca) {
		MarcaEntity entity = entityMapper.toEntity(marca);
		MarcaEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Marca> buscarId(int idMarca) {
		return jpaRepositorio.findById(idMarca).map(entityMapper::toDominio);
	}

	@Override
	public List<Marca> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idMarca) {
		jpaRepositorio.deleteById(idMarca);
	}

}
