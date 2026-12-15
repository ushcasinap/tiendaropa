package com.uisrael.tiendaropa.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.PedidoEntity;

public interface IPedidoJpaRepositorio extends JpaRepository<PedidoEntity, Integer> {

}
