package com.krakedev.clientes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.clientes.entidades.Cliente;
import com.krakedev.clientes.services.ServicioCliente;

public class ServicioClienteTest {

    private ServicioCliente servicio;

    // Antes de cada prueba se crea una nueva instancia
    // para que las pruebas sean independientes
    @BeforeEach
    public void inicializar() {
        servicio = new ServicioCliente();
    }

    // =====================================================
    // PRUEBAS DEL MÉTODO CREAR
    // =====================================================

    @Test
    public void testCrearClienteCorrectamente() {

        // Crear cliente usando constructor vacío y setters
        Cliente cliente = new Cliente();
        cliente.setCedula("123");
        cliente.setNombre("Carlos");
        cliente.setApellido("Perez");
        cliente.setEmail("carlos@gmail.com");

        // Ejecutar método crear
        Cliente resultado = servicio.crear(cliente);

        // Verificar que sí se creó
        assertEquals(cliente, resultado);

        // Verificar que exista en la lista
        assertEquals(1, servicio.listar().size());
    }

    @Test
    public void testCrearClienteDuplicado() {

        // Primer cliente
        Cliente cliente1 = new Cliente();
        cliente1.setCedula("123");
        cliente1.setNombre("Carlos");
        cliente1.setApellido("Perez");
        cliente1.setEmail("carlos@gmail.com");

        servicio.crear(cliente1);

        // Segundo cliente con misma cédula
        Cliente cliente2 = new Cliente();
        cliente2.setCedula("123");
        cliente2.setNombre("Juan");
        cliente2.setApellido("Lopez");
        cliente2.setEmail("juan@gmail.com");

        Cliente resultado = servicio.crear(cliente2);

        // Debe retornar null porque ya existe esa cédula
        assertNull(resultado);

        // Debe existir solo un cliente
        assertEquals(1, servicio.listar().size());
    }

    // =====================================================
    // PRUEBAS DEL MÉTODO BUSCARCLIENTE
    // =====================================================

    @Test
    public void testBuscarClienteExistente() {

        Cliente cliente = new Cliente();
        cliente.setCedula("456");
        cliente.setNombre("Ana");
        cliente.setApellido("Mora");
        cliente.setEmail("ana@gmail.com");

        servicio.crear(cliente);

        Cliente resultado = servicio.buscarCliente("456");

        // Verificar que sí encuentre el cliente
        assertEquals(cliente, resultado);
    }

    @Test
    public void testBuscarClienteNoExistente() {

        Cliente resultado = servicio.buscarCliente("999");

        // Debe retornar null porque no existe
        assertNull(resultado);
    }

    // =====================================================
    // PRUEBAS DEL MÉTODO LISTAR
    // =====================================================

    @Test
    public void testListarClientes() {

        Cliente cliente1 = new Cliente();
        cliente1.setCedula("111");
        cliente1.setNombre("Pedro");
        cliente1.setApellido("Gomez");
        cliente1.setEmail("pedro@gmail.com");

        Cliente cliente2 = new Cliente();
        cliente2.setCedula("222");
        cliente2.setNombre("Maria");
        cliente2.setApellido("Lopez");
        cliente2.setEmail("maria@gmail.com");

        servicio.crear(cliente1);
        servicio.crear(cliente2);

        List<Cliente> clientes = servicio.listar();

        // Verificar que existan 2 clientes
        assertEquals(2, clientes.size());
    }

    @Test
    public void testListarSinClientes() {

        List<Cliente> clientes = servicio.listar();

        // La lista debe iniciar vacía
        assertEquals(0, clientes.size());
    }

    // =====================================================
    // PRUEBAS DEL MÉTODO ACTUALIZAR
    // =====================================================

    @Test
    public void testActualizarClienteExistente() {

        Cliente cliente = new Cliente();
        cliente.setCedula("333");
        cliente.setNombre("Luis");
        cliente.setApellido("Mena");
        cliente.setEmail("luis@gmail.com");

        servicio.crear(cliente);

        // Datos nuevos
        Cliente actualizado = new Cliente();
        actualizado.setNombre("Luis Alberto");
        actualizado.setApellido("Ramirez");

        Cliente resultado = servicio.actualizar("333", actualizado);

        // Verificar actualización
        assertEquals("Luis Alberto", resultado.getNombre());
        assertEquals("Ramirez", resultado.getApellido());

        // Verificar que la cédula siga igual
        assertEquals("333", resultado.getCedula());
    }

    @Test
    public void testActualizarClienteNoExistente() {

        Cliente actualizado = new Cliente();
        actualizado.setNombre("Nuevo");
        actualizado.setApellido("Apellido");

        Cliente resultado = servicio.actualizar("999", actualizado);

        // Debe retornar null porque no existe
        assertNull(resultado);
    }

    // =====================================================
    // PRUEBAS DEL MÉTODO ELIMINAR
    // =====================================================

    @Test
    public void testEliminarClienteExistente() {

        Cliente cliente = new Cliente();
        cliente.setCedula("777");
        cliente.setNombre("Jorge");
        cliente.setApellido("Mora");
        cliente.setEmail("jorge@gmail.com");

        servicio.crear(cliente);

        boolean eliminado = servicio.eliminar("777");

        // Debe retornar true porque sí se eliminó
        assertTrue(eliminado);

        // La lista debe quedar vacía
        assertEquals(0, servicio.listar().size());
    }

    @Test
    public void testEliminarClienteNoExistente() {

        boolean eliminado = servicio.eliminar("000");

        // Debe retornar false porque no existe
        assertFalse(eliminado);
    }
}