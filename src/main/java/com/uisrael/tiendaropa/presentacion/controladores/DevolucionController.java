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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IDevolucionCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.DevolucionRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.DevolucionResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IDevolucionDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/devoluciones")
public class DevolucionController {

	private final IDevolucionCasoUso devolucionCasoUso;
	private final IDevolucionDtoMapper mapper;

	public DevolucionController(IDevolucionCasoUso devolucionCasoUso, IDevolucionDtoMapper mapper) {
		this.devolucionCasoUso = devolucionCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public DevolucionResponseDTO crear(@Valid @RequestBody DevolucionRequestDTO request) {
		return mapper.toResponseDto(devolucionCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<DevolucionResponseDTO> listar() {
		return devolucionCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public DevolucionResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(devolucionCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public DevolucionResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody DevolucionRequestDTO request) {
		return mapper.toResponseDto(devolucionCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		devolucionCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
