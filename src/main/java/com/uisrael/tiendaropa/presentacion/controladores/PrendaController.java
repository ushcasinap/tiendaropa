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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IPrendaCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.PrendaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.PrendaResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IPrendaDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/prendas")
public class PrendaController {

	private final IPrendaCasoUso prendaCasoUso;
	private final IPrendaDtoMapper mapper;

	public PrendaController(IPrendaCasoUso prendaCasoUso, IPrendaDtoMapper mapper) {
		this.prendaCasoUso = prendaCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public PrendaResponseDTO crear(@Valid @RequestBody PrendaRequestDTO request) {
		return mapper.toResponseDto(prendaCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<PrendaResponseDTO> listar() {
		return prendaCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public PrendaResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(prendaCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public PrendaResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody PrendaRequestDTO request) {
		return mapper.toResponseDto(prendaCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		prendaCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
