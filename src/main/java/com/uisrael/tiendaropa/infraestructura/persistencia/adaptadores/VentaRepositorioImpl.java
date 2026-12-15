package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Venta;
import com.uisrael.tiendaropa.dominio.repositorios.IVentaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.VentaEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IVentaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IVentaJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class VentaRepositorioImpl implements IVentaRepositorio {
	private final IVentaJpaRepositorio jpaRepositorio;
	private final IVentaEntityPojoMapper entityMapper;

	// constructor
	public VentaRepositorioImpl(IVentaJpaRepositorio jpaRepositorio, IVentaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Venta guardar(Venta venta) {
		VentaEntity entity = entityMapper.toEntity(venta);
		VentaEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Venta> buscarId(int idVenta) {
		return jpaRepositorio.findById(idVenta).map(entityMapper::toDominio);
	}

	@Override
	public List<Venta> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idVenta) {
		jpaRepositorio.deleteById(idVenta);
	}

}
