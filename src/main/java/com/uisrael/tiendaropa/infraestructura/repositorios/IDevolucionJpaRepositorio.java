package com.uisrael.tiendaropa.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.DevolucionEntity;

public interface IDevolucionJpaRepositorio extends JpaRepository<DevolucionEntity, Integer> {

}
