package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IProveedorCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.ProveedorCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IProveedorRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.ProveedorRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IProveedorEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IProveedorJpaRepositorio;

@Configuration
public class ProveedorConfig {

	@Bean
	IProveedorRepositorio proveedorRepositorio(IProveedorJpaRepositorio jpaRepositorio, IProveedorEntityPojoMapper mapper) {
		return new ProveedorRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IProveedorCasoUso proveedorCasoUso(IProveedorRepositorio repositorio) {
		return new ProveedorCasoUsoImpl(repositorio);
	}

}
