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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IVentaCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.VentaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.VentaResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IVentaDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

	private final IVentaCasoUso ventaCasoUso;
	private final IVentaDtoMapper mapper;

	public VentaController(IVentaCasoUso ventaCasoUso, IVentaDtoMapper mapper) {
		this.ventaCasoUso = ventaCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public VentaResponseDTO crear(@Valid @RequestBody VentaRequestDTO request) {
		return mapper.toResponseDto(ventaCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<VentaResponseDTO> listar() {
		return ventaCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public VentaResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(ventaCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public VentaResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody VentaRequestDTO request) {
		return mapper.toResponseDto(ventaCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		ventaCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
