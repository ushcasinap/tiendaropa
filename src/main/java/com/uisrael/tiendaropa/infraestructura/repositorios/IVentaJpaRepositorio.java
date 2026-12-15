package com.uisrael.tiendaropa.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.VentaEntity;

public interface IVentaJpaRepositorio extends JpaRepository<VentaEntity, Integer> {

}
