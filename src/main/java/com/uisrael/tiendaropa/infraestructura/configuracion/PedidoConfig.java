package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IPedidoCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.PedidoCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IPedidoRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.PedidoRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IPedidoEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IPedidoJpaRepositorio;

@Configuration
public class PedidoConfig {

	@Bean
	IPedidoRepositorio pedidoRepositorio(IPedidoJpaRepositorio jpaRepositorio, IPedidoEntityPojoMapper mapper) {
		return new PedidoRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IPedidoCasoUso pedidoCasoUso(IPedidoRepositorio repositorio) {
		return new PedidoCasoUsoImpl(repositorio);
	}

}
