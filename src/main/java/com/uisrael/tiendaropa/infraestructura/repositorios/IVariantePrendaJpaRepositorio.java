package com.uisrael.tiendaropa.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.VariantePrendaEntity;

public interface IVariantePrendaJpaRepositorio extends JpaRepository<VariantePrendaEntity, Integer> {

}
