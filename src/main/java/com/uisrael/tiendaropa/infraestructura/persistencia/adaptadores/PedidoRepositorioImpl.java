package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Pedido;
import com.uisrael.tiendaropa.dominio.repositorios.IPedidoRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.PedidoEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IPedidoEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IPedidoJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class PedidoRepositorioImpl implements IPedidoRepositorio {
	private final IPedidoJpaRepositorio jpaRepositorio;
	private final IPedidoEntityPojoMapper entityMapper;

	// constructor
	public PedidoRepositorioImpl(IPedidoJpaRepositorio jpaRepositorio, IPedidoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Pedido guardar(Pedido pedido) {
		PedidoEntity entity = entityMapper.toEntity(pedido);
		PedidoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Pedido> buscarId(int idPedido) {
		return jpaRepositorio.findById(idPedido).map(entityMapper::toDominio);
	}

	@Override
	public List<Pedido> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idPedido) {
		jpaRepositorio.deleteById(idPedido);
	}

}
