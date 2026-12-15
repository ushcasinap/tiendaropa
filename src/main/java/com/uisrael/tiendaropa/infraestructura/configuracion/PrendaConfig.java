package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IPrendaCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.PrendaCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IPrendaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.PrendaRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IPrendaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IPrendaJpaRepositorio;

@Configuration
public class PrendaConfig {

	@Bean
	IPrendaRepositorio prendaRepositorio(IPrendaJpaRepositorio jpaRepositorio, IPrendaEntityPojoMapper mapper) {
		return new PrendaRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IPrendaCasoUso prendaCasoUso(IPrendaRepositorio repositorio) {
		return new PrendaCasoUsoImpl(repositorio);
	}

}
