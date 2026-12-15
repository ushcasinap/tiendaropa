package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.DetalleVenta;
import com.uisrael.tiendaropa.dominio.repositorios.IDetalleVentaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.DetalleVentaEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IDetalleVentaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IDetalleVentaJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class DetalleVentaRepositorioImpl implements IDetalleVentaRepositorio {
	private final IDetalleVentaJpaRepositorio jpaRepositorio;
	private final IDetalleVentaEntityPojoMapper entityMapper;

	// constructor
	public DetalleVentaRepositorioImpl(IDetalleVentaJpaRepositorio jpaRepositorio, IDetalleVentaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public DetalleVenta guardar(DetalleVenta detalleVenta) {
		DetalleVentaEntity entity = entityMapper.toEntity(detalleVenta);
		DetalleVentaEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<DetalleVenta> buscarId(int idDetalleVenta) {
		return jpaRepositorio.findById(idDetalleVenta).map(entityMapper::toDominio);
	}

	@Override
	public List<DetalleVenta> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idDetalleVenta) {
		jpaRepositorio.deleteById(idDetalleVenta);
	}

}
