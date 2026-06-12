package com.mx.Productos.service;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Sort;

import static org.mockito.ArgumentMatchers.any;


import com.mx.Productos.dao.IProductoDao;
import com.mx.Productos.dominio.Productos;


class ProductosServiceTest {

	@Mock
	private IProductoDao dao;
	
	//Inyectamos el Mock(dao similado dentro del servicio)
	@InjectMocks
	private ProductosService service;
	
	@BeforeEach
	void setUp() throws Exception {
		//Inicializamos los mocks antes de cada prueba iunitaria
		MockitoAnnotations.openMocks(this);
	}
	
	@Test
	void testGuardar() {
		Productos producto = new Productos (1,"Monitor", "Electronica", 8900.00,20);
		
		//simulacion de guardar desde el dao
		when(dao.save(producto)).thenReturn(producto);
		
		Productos guardado = service.guardar(producto);
		
		assertNotNull(guardado);
		assertEquals("Monitor", guardado.getNombre());
		
		verify(dao).save(producto);
	}
	
	@Test
	void testEditar() {
	       //Datos de prueba: El alumno original y el alumno con los datos modificados
		Productos producOriginal = new Productos (1,"Monitor", "Electronica", 8900.00, 20);
		Productos producModificado = new Productos (1,"nombre Update", "Electronica", 7900.00, 20);
	       
	       //Simulación de comportamientos (Stubbing)
	       // Simulamos que primero lo encuentra en la base de datos
	       when(dao.findById(1)).thenReturn(Optional.of(producOriginal));
	       // Simulamos que guarda los datos modificados con éxito
	       when(dao.save(any(Productos.class))).thenReturn(producModificado);
	       
	       //Ejecución del método del servicio
	       Productos resultado = service.editar(producModificado);
	       
	       //Aseveraciones (Assertions)
	       assertNotNull(resultado);
	       assertEquals("nombre Update", resultado.getNombre());
	       assertEquals(7900.00, resultado.getPrecio());
	       assertEquals(1, resultado.getId());
	       
	       //Verificaciones de interacciones con el DAO
	       verify(dao).save(any(Productos.class));
	    }
	
	void testBuscar() {
		Productos produc = new Productos (1,"Monitor", "Electronica", 8900.00, 20);
		when(dao.findById(1)).thenReturn(Optional.of(produc));
		
		Productos buscado = service.buscar(1);
		
		assertNotNull(buscado);
		
		verify(dao).findById(1);
	}
	
	@Test
	void testEliminar() {
		service.eliminar(1);
		verify(dao).deleteById(1);
	}
	
	@Test
	void testListar() {
		List<Productos> lista = Arrays.asList(
				new Productos (1,"Monitor", "Electronica", 8900.00, 20),
				new Productos (2,"S23", "Telefonia", 7900.00, 10),
				new Productos (3,"jarra cristal", "cristaleria", 800.00, 50)
				);
		
		//simulamos el compartamiuento del DAO
		when(dao.findAll(any(Sort.class))).thenReturn(lista);
		
		//Ejecutamos la llamada de dao
		List<Productos> resultado = service.listar();
		
		//Assertiones
		assertEquals(3, resultado.size());
		
		//verificamos que el mock DAO llamo al menos una vez al metodo findAll
		verify(dao).findAll(any(Sort.class));
	}
	
	@Test
	void testBuscarPorNombre() {
		//daot simulados
		Productos p1 = new Productos (1,"Monitor", "Electronica", 8900.00, 20);
		Productos p2 = new Productos (2,"S23", "Telefonia", 7900.00, 10);
		
		//simulamos el comprtamiento
		when(dao.findByNombreIgnoreCase("S23")).thenReturn(p2);
		
		Productos encontrado = service.buscarPorNombre("S23");
		
		assertNotNull(encontrado);
		assertEquals("S23", encontrado.getNombre());
		
		verify(dao).findByNombreIgnoreCase("S23");
	}
	
	@Test
	void testBuscarPorStatus() {
		//daot simulados
		Productos p1 = new Productos (1,"Monitor", "Electronica", 8900.00, 20);
		Productos p2 = new Productos (2,"TV Samsung", "Electronica", 9000.00, 15);

		
		when(dao.findByAreaIgnoreCase("Electronica")).thenReturn(Arrays.asList(p1,p2));
		
		List<Productos> resusltado = service.buscarPorArea("Electronica");
		

		assertEquals(2, resusltado.size());
		assertEquals("Electronica", resusltado.get(1).getArea());
		
		verify(dao).findByAreaIgnoreCase("Electronica");
		
	}

}
