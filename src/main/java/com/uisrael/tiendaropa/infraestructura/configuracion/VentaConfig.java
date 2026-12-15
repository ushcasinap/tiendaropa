package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IVentaCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.VentaCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IVentaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.VentaRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IVentaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IVentaJpaRepositorio;

@Configuration
public class VentaConfig {

	@Bean
	IVentaRepositorio ventaRepositorio(IVentaJpaRepositorio jpaRepositorio, IVentaEntityPojoMapper mapper) {
		return new VentaRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IVentaCasoUso ventaCasoUso(IVentaRepositorio repositorio) {
		return new VentaCasoUsoImpl(repositorio);
	}

}
