package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IVariantePrendaCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.VariantePrendaCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IVariantePrendaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.VariantePrendaRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IVariantePrendaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IVariantePrendaJpaRepositorio;

@Configuration
public class VariantePrendaConfig {

	@Bean
	IVariantePrendaRepositorio variantePrendaRepositorio(IVariantePrendaJpaRepositorio jpaRepositorio, IVariantePrendaEntityPojoMapper mapper) {
		return new VariantePrendaRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IVariantePrendaCasoUso variantePrendaCasoUso(IVariantePrendaRepositorio repositorio) {
		return new VariantePrendaCasoUsoImpl(repositorio);
	}

}
