package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Proveedor;
import com.uisrael.tiendaropa.dominio.repositorios.IProveedorRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.ProveedorEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IProveedorEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IProveedorJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class ProveedorRepositorioImpl implements IProveedorRepositorio {
	private final IProveedorJpaRepositorio jpaRepositorio;
	private final IProveedorEntityPojoMapper entityMapper;

	// constructor
	public ProveedorRepositorioImpl(IProveedorJpaRepositorio jpaRepositorio, IProveedorEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Proveedor guardar(Proveedor proveedor) {
		ProveedorEntity entity = entityMapper.toEntity(proveedor);
		ProveedorEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Proveedor> buscarId(int idProveedor) {
		return jpaRepositorio.findById(idProveedor).map(entityMapper::toDominio);
	}

	@Override
	public List<Proveedor> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idProveedor) {
		jpaRepositorio.deleteById(idProveedor);
	}

}
