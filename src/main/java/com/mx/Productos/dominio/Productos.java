package com.mx.Productos.dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="PRODUCTOS_BD")
@Data
public class Productos {
	
	@Id
	private Integer id;
	private String nombre;
	private String area;
	private Double precio;
	private Integer stock;
	
	public Productos(Integer id, String nombre, String area, Double precio, Integer stock) {
		this.id = id;
		this.nombre = nombre;
		this.area = area;
		this.precio = precio;
		this.stock = stock;
	}
	
	public Productos() {
	}
	
	

}
