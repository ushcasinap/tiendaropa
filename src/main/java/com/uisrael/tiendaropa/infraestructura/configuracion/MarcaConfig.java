package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IMarcaCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.MarcaCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IMarcaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.MarcaRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IMarcaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IMarcaJpaRepositorio;

@Configuration
public class MarcaConfig {

	@Bean
	IMarcaRepositorio marcaRepositorio(IMarcaJpaRepositorio jpaRepositorio, IMarcaEntityPojoMapper mapper) {
		return new MarcaRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IMarcaCasoUso marcaCasoUso(IMarcaRepositorio repositorio) {
		return new MarcaCasoUsoImpl(repositorio);
	}

}
