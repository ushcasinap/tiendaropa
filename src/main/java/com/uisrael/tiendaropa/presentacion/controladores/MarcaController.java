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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IMarcaCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.MarcaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.MarcaResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IMarcaDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {

	private final IMarcaCasoUso marcaCasoUso;
	private final IMarcaDtoMapper mapper;

	public MarcaController(IMarcaCasoUso marcaCasoUso, IMarcaDtoMapper mapper) {
		this.marcaCasoUso = marcaCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public MarcaResponseDTO crear(@Valid @RequestBody MarcaRequestDTO request) {
		return mapper.toResponseDto(marcaCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<MarcaResponseDTO> listar() {
		return marcaCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public MarcaResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(marcaCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public MarcaResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody MarcaRequestDTO request) {
		return mapper.toResponseDto(marcaCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		marcaCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
