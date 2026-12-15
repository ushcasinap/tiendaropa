package com.uisrael.tiendaropa.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.DetalleVentaEntity;

public interface IDetalleVentaJpaRepositorio extends JpaRepository<DetalleVentaEntity, Integer> {

}
