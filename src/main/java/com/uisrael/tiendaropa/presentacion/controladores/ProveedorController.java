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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IProveedorCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.ProveedorRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.ProveedorResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IProveedorDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

	private final IProveedorCasoUso proveedorCasoUso;
	private final IProveedorDtoMapper mapper;

	public ProveedorController(IProveedorCasoUso proveedorCasoUso, IProveedorDtoMapper mapper) {
		this.proveedorCasoUso = proveedorCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProveedorResponseDTO crear(@Valid @RequestBody ProveedorRequestDTO request) {
		return mapper.toResponseDto(proveedorCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<ProveedorResponseDTO> listar() {
		return proveedorCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public ProveedorResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(proveedorCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public ProveedorResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody ProveedorRequestDTO request) {
		return mapper.toResponseDto(proveedorCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		proveedorCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
