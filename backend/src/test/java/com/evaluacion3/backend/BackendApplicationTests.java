/*
package com.evaluacion3.backend;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.evaluacion3.backend.Clases.Cotizacion;
import com.evaluacion3.backend.Clases.Item;
import com.evaluacion3.backend.Clases.Variante;
import com.evaluacion3.backend.ControlServicio.ServicioCotizacion;
import com.evaluacion3.backend.ControlServicio.ServicioPrecio;
import com.evaluacion3.backend.DBMueble.Estado;
import com.evaluacion3.backend.DBMueble.Mueble;
import com.evaluacion3.backend.DBMueble.ServicioMueble;
import com.evaluacion3.backend.DBMueble.Tamano;
import com.evaluacion3.backend.Patrones.CreacionMesa;
import com.evaluacion3.backend.Patrones.CreacionSilla;
import com.evaluacion3.backend.Patrones.CreacionSillon;

@SpringBootTest
@Transactional
class BackendApplicationTests
{
	@Autowired
	private ServicioMueble servicioMueble;

	@Autowired
	private ServicioCotizacion servicioCotizacion;

	@Autowired
	private ServicioPrecio servicioPrecio;

	//Precios
	@Test
	void calcularPrecioNormal()
	{
		//Creacion mueble
		Mueble mesa = new Mueble("Mesa", "Tradicional", 25000, 8, Estado.ACTIVO, Tamano.MEDIANO, "Madera");

		//Calculo precio
		int precio = servicioPrecio.CalcularPrecio(mesa, List.of());

		//Test
		assertEquals(25000, precio);
	}

	@Test
	void calcularPrecioVariante()
	{
		//Creacion mueble
		Mueble mesa = new Mueble("Mesa",
		"Tradicional",
		25000,
		8, Estado.ACTIVO,
		Tamano.MEDIANO,
		"Madera");
		
		//Creacion variantes
		Variante ruedas = new Variante("Ruedas", 2500);
		Variante barniz = new Variante("Barniz Premium", 1500);

		//Calculo precio
		int precio = servicioPrecio.CalcularPrecio(mesa, List.of(ruedas, barniz));

		//Test
		assertEquals(29000, precio);
	}

	//Cotizacion
	@Test
	void cotizacionSimple() throws Exception
	{
		//Creacion mueble
		Mueble mesa = new CreacionMesa().crearMueble();
		mesa.setStock(10);
		servicioMueble.crearMueble(mesa);

		//Creacion cotizacion
		Cotizacion cotizacion = new Cotizacion();
		cotizacion.ingresarItem(new Item(mesa, 5));

		//Confirmar cotizacion
		servicioCotizacion.confirmarCotizacion(cotizacion);

		//Sincronizar
		mesa = servicioMueble.buscarMuebleID(mesa.getid_mueble());

		//Test
		assertEquals(5, mesa.getStock());
	}

	@Test
	void cotizacionAvanzada() throws Exception
	{
		//Creacion muebles
		Mueble mesa = new CreacionMesa().crearMueble();
		mesa.setStock(10);

		Mueble silla = new CreacionSilla().crearMueble();
		silla.setStock(8);

		servicioMueble.crearMueble(mesa);
		servicioMueble.crearMueble(silla);

		//Creacion variantes
		Variante ruedas = new Variante("Ruedas metalicas", 500);
		Variante barniz = new Variante("Barniz Premium", 500);

		//Creacion cotizacion
		Cotizacion cotizacion = new Cotizacion();
		cotizacion.ingresarItem(new Item(mesa, ruedas, 3));
		cotizacion.ingresarItem(new Item(silla, barniz, 5));

		//Confirmar cotizacion
		servicioCotizacion.confirmarCotizacion(cotizacion);

		//Sincronizar
		mesa = servicioMueble.buscarMuebleID(mesa.getid_mueble());
		silla = servicioMueble.buscarMuebleID(silla.getid_mueble());

		//Test
		assertEquals(7, mesa.getStock());
		assertEquals(3, silla.getStock());
	}

	@Test
	void cotizacionErronea() throws Exception
	{
		//Creacion mueble
		Mueble mesa = new CreacionMesa().crearMueble();
		mesa.setStock(5);
		servicioMueble.crearMueble(mesa);

		//Creacion cotizacion
		Cotizacion cotizacion = new Cotizacion();
		cotizacion.ingresarItem(new Item(mesa, 7));

		//Test
		Exception e = assertThrows(Exception.class, () -> servicioCotizacion.confirmarCotizacion(cotizacion));
		e.getMessage();
	}

	@Test
	void crud()
	{
		//Creacion mueble con un precio base de 15000 y stock de 10
		Mueble sillon = new CreacionSillon().crearMueble();
		sillon.setPrecio_base(15000);
		sillon.setStock(10);
		servicioMueble.crearMueble(sillon);

		//Buscar
		Mueble test = servicioMueble.buscarMuebleID(sillon.getid_mueble());
		assertEquals(sillon.getid_mueble(), test.getid_mueble());

		//Actualizar para que tenga un precio base de 40000 y stock de 2
		Mueble sillonNuevo = new Mueble();
		sillonNuevo.setPrecio_base(40000);
		sillonNuevo.setStock(2);

		servicioMueble.actualizarMueble(sillon.getid_mueble(), sillonNuevo);
		sillon = servicioMueble.buscarMuebleID(sillon.getid_mueble()); //Sincroniza el sillon con el que está en la base de datos

		assertEquals(40000, sillon.getPrecio_base());
		assertEquals(2, sillon.getStock());

		//Desactivar
		servicioMueble.desactivarMueble(sillon.getid_mueble());
		sillon = servicioMueble.buscarMuebleID(sillon.getid_mueble()); //Sincroniza el sillon con el que está en la base de datos

		assertEquals(Estado.INACTIVO, sillon.getEstado());
	}
}
*/