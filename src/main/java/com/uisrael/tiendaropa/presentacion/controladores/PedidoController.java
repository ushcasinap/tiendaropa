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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IPedidoCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.PedidoRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.PedidoResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IPedidoDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

	private final IPedidoCasoUso pedidoCasoUso;
	private final IPedidoDtoMapper mapper;

	public PedidoController(IPedidoCasoUso pedidoCasoUso, IPedidoDtoMapper mapper) {
		this.pedidoCasoUso = pedidoCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public PedidoResponseDTO crear(@Valid @RequestBody PedidoRequestDTO request) {
		return mapper.toResponseDto(pedidoCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<PedidoResponseDTO> listar() {
		return pedidoCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public PedidoResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(pedidoCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public PedidoResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody PedidoRequestDTO request) {
		return mapper.toResponseDto(pedidoCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		pedidoCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
