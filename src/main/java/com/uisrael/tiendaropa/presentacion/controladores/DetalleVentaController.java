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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IDetalleVentaCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.DetalleVentaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.DetalleVentaResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IDetalleVentaDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/detalleventas")
public class DetalleVentaController {

	private final IDetalleVentaCasoUso detalleVentaCasoUso;
	private final IDetalleVentaDtoMapper mapper;

	public DetalleVentaController(IDetalleVentaCasoUso detalleVentaCasoUso, IDetalleVentaDtoMapper mapper) {
		this.detalleVentaCasoUso = detalleVentaCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public DetalleVentaResponseDTO crear(@Valid @RequestBody DetalleVentaRequestDTO request) {
		return mapper.toResponseDto(detalleVentaCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<DetalleVentaResponseDTO> listar() {
		return detalleVentaCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public DetalleVentaResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(detalleVentaCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public DetalleVentaResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody DetalleVentaRequestDTO request) {
		return mapper.toResponseDto(detalleVentaCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		detalleVentaCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
