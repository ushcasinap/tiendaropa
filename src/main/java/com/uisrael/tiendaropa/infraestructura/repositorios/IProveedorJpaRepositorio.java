package com.uisrael.tiendaropa.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.ProveedorEntity;

public interface IProveedorJpaRepositorio extends JpaRepository<ProveedorEntity, Integer> {

}
