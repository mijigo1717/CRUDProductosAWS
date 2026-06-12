package com.mx.Productos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Productos.dominio.Productos;
import com.mx.Productos.service.ProductosService;


@RestController
@RequestMapping("productos")
@CrossOrigin
public class ProductosController {

	
	@Autowired
	private ProductosService service;
	
	@GetMapping("listar")
	public ResponseEntity<List<Productos>> listar(){
		List<Productos> lista = service.listar();
		
		if(lista.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.status(HttpStatus.OK).body(lista);
		}	
	}
	
	@PostMapping("guardar")
	public ResponseEntity<?> guardar(@RequestBody Productos p){
		Productos aux = service.buscar(p.getId());
		
		if(aux == null) {
			return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(p));
		}else {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Error: Ese ID ya esiste , intenta con otro");
		}
	}
	
	@GetMapping("buscar/id")
	public ResponseEntity<Productos> buscar (@PathVariable int id){
		Productos aux = service.buscar(id);
		
		if(aux == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}else {
			return ResponseEntity.status(HttpStatus.OK).body(aux);
		}
	}
	
	@PutMapping("editar")
	public ResponseEntity<Productos> editar(@RequestBody Productos p){
		return ResponseEntity.status(HttpStatus.OK).body(service.editar(p));
	}
	
	@DeleteMapping("eliminar/{id}")
	public ResponseEntity<String> eliminar (@PathVariable int id){
		service.eliminar(id);
		return ResponseEntity.status(HttpStatus.OK).body("Mensaje: Eliminacion exitosa!");
	}
	
	@GetMapping("buscar-nombre/{nombre}")
	public ResponseEntity<Productos> buscarPorNombre(@PathVariable String nombre){
		Productos aux = service.buscarPorNombre(nombre);
		
		if(aux == null ) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}else {
			return ResponseEntity.status(HttpStatus.OK).body(aux);
		}
	}
	
	@GetMapping ("buscar-area")
	public ResponseEntity<List<Productos>> buscarPorArea(@RequestParam String area){
		List<Productos> lista = service.buscarPorArea(area);
		
		if(lista.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.status(HttpStatus.OK).body(lista);
		}
	}
}
