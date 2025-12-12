package com.evaluacion3.backend.DBMueble;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mueble")

//Clase
public class ControladorMueble
{
    @Autowired
    private ServicioMueble servicioMueble;

    //Crear
    @PostMapping
    public Mueble crearMueble(@RequestBody Mueble mueble)
    {
        return servicioMueble.crearMueble(mueble);
    }

    //Buscar
    @GetMapping
    public List<Mueble> buscarMuebles()
    {
        return servicioMueble.buscarMuebles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mueble> buscarMuebleID(@PathVariable("id") int id_mueble)
    {
        try
        {
            Mueble mueble = servicioMueble.buscarMuebleID(id_mueble);
            return ResponseEntity.ok(mueble);
        }
        catch (RuntimeException e)
        {
            return ResponseEntity.notFound().build();
        }
    }

    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Mueble> actualizarMueble(@PathVariable("id") int id_mueble, @RequestBody Mueble datos)
    {
        try
        {
            Mueble mueble = servicioMueble.actualizarMueble(id_mueble, datos);
            return ResponseEntity.ok(mueble);
        }
        catch (RuntimeException e)
        {
            return ResponseEntity.notFound().build();
        }
    }

    //Activar
    @PutMapping("/{id}/activar")
    public ResponseEntity<Mueble> activarMueble(@PathVariable("id") int id_mueble)
    {
        try
        {
            Mueble mueble = servicioMueble.activarMueble(id_mueble);
            return ResponseEntity.ok(mueble);
        }
        catch (RuntimeException e)
        {
            return ResponseEntity.notFound().build();
        }
    }

    //Desactivar
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<Mueble> desactivarMueble(@PathVariable("id") int id_mueble)
    {
        try
        {
            Mueble mueble = servicioMueble.desactivarMueble(id_mueble);
            return ResponseEntity.ok(mueble);
        }
        catch (RuntimeException e)
        {
            return ResponseEntity.notFound().build();
        }
    }

    //Remover
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerMueble(@PathVariable("id") int id_mueble)
    {
        try
        {
            servicioMueble.removerMueble(id_mueble);
            return ResponseEntity.noContent().build();
        }
        catch (RuntimeException e)
        {
            return ResponseEntity.notFound().build();
        }
    }
}