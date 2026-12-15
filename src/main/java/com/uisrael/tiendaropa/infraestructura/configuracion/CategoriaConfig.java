package com.uisrael.tiendaropa.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.ICategoriaCasoUso;
import com.uisrael.tiendaropa.aplicacion.casosuso.impl.CategoriaCasoUsoImpl;
import com.uisrael.tiendaropa.dominio.repositorios.ICategoriaRepositorio;
import com.uisrael.tiendaropa.infraestructura.persistencia.adaptadores.CategoriaRepositorioImpl;
import com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores.ICategoriaEntityPojoMapper;
import com.uisrael.tiendaropa.infraestructura.repositorios.ICategoriaJpaRepositorio;

@Configuration
public class CategoriaConfig {

	@Bean
	ICategoriaRepositorio categoriaRepositorio(ICategoriaJpaRepositorio jpaRepositorio, ICategoriaEntityPojoMapper mapper) {
		return new CategoriaRepositorioImpl(jpaRepositorio, mapper);
	}

	@Bean
	ICategoriaCasoUso categoriaCasoUso(ICategoriaRepositorio repositorio) {
		return new CategoriaCasoUsoImpl(repositorio);
	}

}
