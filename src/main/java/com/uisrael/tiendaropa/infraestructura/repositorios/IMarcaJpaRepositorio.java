package com.uisrael.tiendaropa.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.MarcaEntity;

public interface IMarcaJpaRepositorio extends JpaRepository<MarcaEntity, Integer> {

}
