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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IVariantePrendaCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.VariantePrendaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.VariantePrendaResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IVariantePrendaDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/variantes")
public class VariantePrendaController {

	private final IVariantePrendaCasoUso variantePrendaCasoUso;
	private final IVariantePrendaDtoMapper mapper;

	public VariantePrendaController(IVariantePrendaCasoUso variantePrendaCasoUso, IVariantePrendaDtoMapper mapper) {
		this.variantePrendaCasoUso = variantePrendaCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public VariantePrendaResponseDTO crear(@Valid @RequestBody VariantePrendaRequestDTO request) {
		return mapper.toResponseDto(variantePrendaCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<VariantePrendaResponseDTO> listar() {
		return variantePrendaCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public VariantePrendaResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(variantePrendaCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public VariantePrendaResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody VariantePrendaRequestDTO request) {
		return mapper.toResponseDto(variantePrendaCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		variantePrendaCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
