package com.example.baozistore.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.baozistore.model.Pedido;
import com.example.baozistore.repository.PedidoRepository;

@RestController
@RequestMapping({ "/pedidos" })
public class PedidoController {

	private PedidoRepository repository;

	PedidoController(PedidoRepository pedidoRepository) {
		this.repository = pedidoRepository;
	}

	// GET - listar todos
	@GetMapping
	public List<?> findAll() {
		return repository.findAll();
	}

	// GET /{id} - consultar por ID
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable long id) {
		return repository.findById(id).map(record -> ResponseEntity.ok().body(record))
				.orElse(ResponseEntity.notFound().build());
	}

	// POST - criar
	@PostMapping
	public Pedido create(@RequestBody Pedido pedido) {
		return repository.save(pedido);
	}

	// PUT /{id} - atualizar (opcional)
	@PutMapping(value = "/{id}")
	public ResponseEntity<?> update(@PathVariable("id") long id, @RequestBody Pedido pedido) {
		return repository.findById(id).map(record -> {
			record.setClienteId(pedido.getClienteId());
			record.setProdutoId(pedido.getProdutoId());
			record.setQuantidade(pedido.getQuantidade());
			Pedido updated = repository.save(record);
			return ResponseEntity.ok().body(updated);
		}).orElse(ResponseEntity.notFound().build());
	}

	// DELETE /{id} - apagar
	@DeleteMapping(path = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable long id) {
		return repository.findById(id).map(record -> {
			repository.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}
}
