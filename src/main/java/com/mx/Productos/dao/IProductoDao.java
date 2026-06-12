package com.mx.Productos.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Productos.dominio.Productos;

@Repository
public interface IProductoDao extends JpaRepository<Productos,Integer> {

	
	List<Productos> findByAreaIgnoreCase(String area);
	
	Productos findByNombreIgnoreCase(String nombre);
}
