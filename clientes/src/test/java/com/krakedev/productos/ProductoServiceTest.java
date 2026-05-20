package com.krakedev.productos;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.productos.entidades.Producto;
import com.krakedev.productos.services.ProductoService;

public class ProductoServiceTest {

	private ProductoService productoService;

	// Antes de cada prueba se crea una nueva instancia
	// para que todas las pruebas sean independientes
	@BeforeEach
	public void inicializar() {
		productoService = new ProductoService();
	}

	// =====================================================
	// 1. Crear producto exitosamente
	// =====================================================

	@Test
	public void testCrearProductoExitoso() {

		Producto producto = new Producto();
		producto.setCodigo(1);
		producto.setNombre("Laptop");
		producto.setPrecio(1200.50);
		producto.setStock(10);

		Producto resultado = productoService.crear(producto);

		// Se espera que el producto sea creado correctamente
		assertEquals(producto, resultado);

		// Se verifica que exista un producto en la lista
		assertEquals(1, productoService.listar().size());
	}

	// =====================================================
	// 2. Crear producto duplicado
	// =====================================================

	@Test
	public void testCrearProductoDuplicado() {

		Producto producto1 = new Producto();
		producto1.setCodigo(1);
		producto1.setNombre("Mouse");
		producto1.setPrecio(25.0);
		producto1.setStock(15);

		productoService.crear(producto1);

		Producto producto2 = new Producto();
		producto2.setCodigo(1);
		producto2.setNombre("Teclado");
		producto2.setPrecio(40.0);
		producto2.setStock(20);

		Producto resultado = productoService.crear(producto2);

		// Se espera null porque ya existe el código
		assertNull(resultado);

		// La lista debe tener solo un producto
		assertEquals(1, productoService.listar().size());
	}

	// =====================================================
	// 3. Buscar producto existente
	// =====================================================

	@Test
	public void testBuscarProductoExistente() {

		Producto producto = new Producto();
		producto.setCodigo(2);
		producto.setNombre("Monitor");
		producto.setPrecio(300.0);
		producto.setStock(5);

		productoService.crear(producto);

		Producto resultado = productoService.buscarPorCodigo(2);

		// Se espera encontrar el producto
		assertEquals(producto, resultado);
	}

	// =====================================================
	// 4. Buscar producto no existente
	// =====================================================

	@Test
	public void testBuscarProductoNoExistente() {

		Producto resultado = productoService.buscarPorCodigo(99);

		// Se espera null porque el producto no existe
		assertNull(resultado);
	}

	// =====================================================
	// 5. Listar productos
	// =====================================================

	@Test
	public void testListarProductos() {

		Producto producto1 = new Producto();
		producto1.setCodigo(1);
		producto1.setNombre("Laptop");
		producto1.setPrecio(1500.0);
		producto1.setStock(8);

		Producto producto2 = new Producto();
		producto2.setCodigo(2);
		producto2.setNombre("Impresora");
		producto2.setPrecio(250.0);
		producto2.setStock(3);

		productoService.crear(producto1);
		productoService.crear(producto2);

		List<Producto> productos = productoService.listar();

		// Se espera que existan 2 productos en la lista
		assertEquals(2, productos.size());
	}

	// =====================================================
	// 6. Actualizar producto no existente
	// =====================================================

	@Test
	public void testActualizarProductoNoExistente() {

		Producto actualizado = new Producto();
		actualizado.setNombre("Nuevo");
		actualizado.setPrecio(500.0);
		actualizado.setStock(2);

		Producto resultado = productoService.actualizar(100, actualizado);

		// Se espera null porque el producto no existe
		assertNull(resultado);
	}

	// =====================================================
	// 7. Actualizar producto existente
	// =====================================================

	@Test
	public void testActualizarProductoExistente() {

		Producto producto = new Producto();
		producto.setCodigo(3);
		producto.setNombre("Tablet");
		producto.setPrecio(400.0);
		producto.setStock(7);

		productoService.crear(producto);

		Producto actualizado = new Producto();
		actualizado.setNombre("Tablet Pro");
		actualizado.setPrecio(600.0);
		actualizado.setStock(10);

		Producto resultado = productoService.actualizar(3, actualizado);

		// Se espera que el producto sea actualizado correctamente
		assertEquals("Tablet Pro", resultado.getNombre());
		assertEquals(600.0, resultado.getPrecio());
		assertEquals(10, resultado.getStock());
	}

	// =====================================================
	// 8. Eliminar producto existente
	// =====================================================

	@Test
	public void testEliminarProductoExistente() {

		Producto producto = new Producto();
		producto.setCodigo(4);
		producto.setNombre("Celular");
		producto.setPrecio(900.0);
		producto.setStock(6);

		productoService.crear(producto);

		boolean eliminado = productoService.eliminar(4);

		// Se espera true porque el producto sí existe
		assertTrue(eliminado);

		// La lista debe quedar vacía
		assertEquals(0, productoService.listar().size());
	}

	// =====================================================
	// 9. Eliminar producto no existente
	// =====================================================

	@Test
	public void testEliminarProductoNoExistente() {

		boolean eliminado = productoService.eliminar(999);

		// Se espera false porque el producto no existe
		assertFalse(eliminado);
	}
}