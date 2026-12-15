package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IClienteCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.ClienteCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.IClienteRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.ClienteRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.IClienteEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.IClienteJpaRepositorio;

@Configuration
public class ClienteConfig {

	@Bean
	IClienteRepositorio clienteRepositorio(IClienteJpaRepositorio jpaRepositorio, IClienteEntityPojoMapper mapper) {
		return new ClienteRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	IClienteCasoUso clienteCasoUso(IClienteRepositorio repositorio) {
		return new ClienteCasoUsoImpl(repositorio);
	}

}
