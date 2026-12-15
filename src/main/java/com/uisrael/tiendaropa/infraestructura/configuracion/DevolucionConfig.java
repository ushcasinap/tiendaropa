package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IDevolucionCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.DevolucionCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IDevolucionRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.DevolucionRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IDevolucionEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IDevolucionJpaRepositorio;

@Configuration
public class DevolucionConfig {

	@Bean
	IDevolucionRepositorio devolucionRepositorio(IDevolucionJpaRepositorio jpaRepositorio, IDevolucionEntityPojoMapper mapper) {
		return new DevolucionRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IDevolucionCasoUso devolucionCasoUso(IDevolucionRepositorio repositorio) {
		return new DevolucionCasoUsoImpl(repositorio);
	}

}
