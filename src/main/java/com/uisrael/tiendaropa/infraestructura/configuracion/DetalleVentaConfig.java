package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IDetalleVentaCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.DetalleVentaCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IDetalleVentaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.DetalleVentaRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IDetalleVentaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IDetalleVentaJpaRepositorio;

@Configuration
public class DetalleVentaConfig {

	@Bean
	IDetalleVentaRepositorio detalleVentaRepositorio(IDetalleVentaJpaRepositorio jpaRepositorio, IDetalleVentaEntityPojoMapper mapper) {
		return new DetalleVentaRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IDetalleVentaCasoUso detalleVentaCasoUso(IDetalleVentaRepositorio repositorio) {
		return new DetalleVentaCasoUsoImpl(repositorio);
	}

}
