package com.uisrael.tiendaropa.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.ICategoriaCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.CategoriaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.CategoriaResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.ICategoriaDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

	private final ICategoriaCasoUso categoriaCasoUso;
	private final ICategoriaDtoMapper mapper;

	public CategoriaController(ICategoriaCasoUso categoriaCasoUso, ICategoriaDtoMapper mapper) {
		this.categoriaCasoUso = categoriaCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public CategoriaResponseDTO crear(@Valid @RequestBody CategoriaRequestDTO request) {
		return mapper.toResponseDto(categoriaCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<CategoriaResponseDTO> listar() {
		return categoriaCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public CategoriaResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(categoriaCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public CategoriaResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody CategoriaRequestDTO request) {
		return mapper.toResponseDto(categoriaCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		categoriaCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
