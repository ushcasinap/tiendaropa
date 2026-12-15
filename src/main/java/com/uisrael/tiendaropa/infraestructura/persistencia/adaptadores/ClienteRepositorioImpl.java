package com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.tiendaropa.dominio.entidades.Cliente;
import com.uisrael.tiendaropa.dominio.repositorios.IClienteRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.ClienteEntity;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IClienteEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IClienteJpaRepositorio;
//implementa la interfaz del dominio con la infraestructura

public class ClienteRepositorioImpl implements IClienteRepositorio {
	private final IClienteJpaRepositorio jpaRepositorio;
	private final IClienteEntityPojoMapper entityMapper;

	// constructor
	public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepositorio, IClienteEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		ClienteEntity entity = entityMapper.toEntity(cliente);
		ClienteEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Cliente> buscarId(int idCliente) {
		return jpaRepositorio.findById(idCliente).map(entityMapper::toDominio);
	}

	@Override
	public List<Cliente> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idCliente) {
		jpaRepositorio.deleteById(idCliente);
	}

}
