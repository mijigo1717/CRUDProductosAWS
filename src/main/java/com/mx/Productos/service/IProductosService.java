package com.mx.Productos.service;

import java.util.List;

import com.mx.Productos.dominio.Productos;

public interface IProductosService {

	
	Productos guardar (Productos p);
	
	Productos editar (Productos p);
	
	Productos buscar (int id);
	
	void eliminar (int id);
	
	List<Productos> listar();
}
