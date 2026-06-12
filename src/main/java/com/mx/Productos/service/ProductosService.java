package com.mx.Productos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.Productos.dao.IProductoDao;
import com.mx.Productos.dominio.Productos;


@Service
public class ProductosService implements IProductosService{
	@Autowired
	private IProductoDao dao;

	@Override
	public Productos guardar(Productos p) {

		return dao.save(p);
	}

	@Override
	public Productos editar(Productos p) {

		return dao.save(p);
	}

	@Override
	public Productos buscar(int id) {
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
	dao.deleteById(id);
	}

	@Override
	public List<Productos> listar() {
		return dao.findAll(Sort.by(Sort.Direction.ASC, "id"));
	}

	
	public Productos buscarPorNombre(String nombre) {
		return dao.findByNombreIgnoreCase(nombre);
	}
	
	public List <Productos> buscarPorArea(String area){
		return dao.findByAreaIgnoreCase(area);
	}
	
}
