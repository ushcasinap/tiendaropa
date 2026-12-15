package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Categoria;
import com.uisrael.tiendaropa.dominio.repositorios.ICategoriaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.CategoriaEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.ICategoriaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.ICategoriaJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class CategoriaRepositorioImpl implements ICategoriaRepositorio {
	private final ICategoriaJpaRepositorio jpaRepositorio;
	private final ICategoriaEntityPojoMapper entityMapper;

	// constructor
	public CategoriaRepositorioImpl(ICategoriaJpaRepositorio jpaRepositorio, ICategoriaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Categoria guardar(Categoria categoria) {
		CategoriaEntity entity = entityMapper.toEntity(categoria);
		CategoriaEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Categoria> buscarId(int idCategoria) {
		return jpaRepositorio.findById(idCategoria).map(entityMapper::toDominio);
	}

	@Override
	public List<Categoria> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idCategoria) {
		jpaRepositorio.deleteById(idCategoria);
	}

}
