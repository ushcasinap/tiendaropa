package com.uisrael.tiendaropa.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.PrendaEntity;

public interface IPrendaJpaRepositorio extends JpaRepository<PrendaEntity, Integer> {

}
