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

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IClienteCasoUso;
import com.uisrael.tiendaropa.presentacion.dto.request.ClienteRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.ClienteResponseDTO;
import com.uisrael.tiendaropa.presentacion.mapeadores.IClienteDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

	private final IClienteCasoUso clienteCasoUso;
	private final IClienteDtoMapper mapper;

	public ClienteController(IClienteCasoUso clienteCasoUso, IClienteDtoMapper mapper) {
		this.clienteCasoUso = clienteCasoUso;
		this.mapper = mapper;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ClienteResponseDTO crear(@Valid @RequestBody ClienteRequestDTO request) {
		return mapper.toResponseDto(clienteCasoUso.guardar(mapper.toDomain(request)));
	}

	@GetMapping
	public List<ClienteResponseDTO> listar() {
		return clienteCasoUso.listarTodos()
				.stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public ClienteResponseDTO buscarId(@PathVariable int id) {
		return mapper.toResponseDto(clienteCasoUso.buscarId(id));
	}

	@PutMapping("/{id}")
	public ClienteResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody ClienteRequestDTO request) {
		return mapper.toResponseDto(clienteCasoUso.actualizar(id, mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		clienteCasoUso.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
