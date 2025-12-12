package com.evaluacion3.backend.ControlServicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evaluacion3.backend.Clases.Cotizacion;

@RestController
@RequestMapping("/cotizacion")

//Clase
public class ControladorCotizacion {

    @Autowired
    private ServicioCotizacion servicioCotizacion;

    @PostMapping
    public ResponseEntity<String> crearCotizacion(@RequestBody Cotizacion cotizacion)
    {
        try
        {
            servicioCotizacion.confirmarCotizacion(cotizacion);
            return ResponseEntity.ok("Cotización confirmada correctamente");
        }
        catch (Exception e)
        {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
