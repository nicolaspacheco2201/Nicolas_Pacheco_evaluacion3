package com.evaluacion3.backend.DBMueble;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

//Clase
public class ServicioMueble
{
    @Autowired
    private RepositorioMueble repositorioMueble;

    //Crear
    public Mueble crearMueble(Mueble mueble)
    {
        return repositorioMueble.save(mueble);
    }

    //buscar
    public List<Mueble> buscarMuebles()
    {
        return repositorioMueble.findAll();
    }

    public Mueble buscarMuebleID(int id_mueble)
    {
        return repositorioMueble.findById(id_mueble)
        .orElseThrow(() -> new RuntimeException("Mueble no encontrado"));
    }

    //Actualizar
    public Mueble actualizarMueble(int id_mueble, Mueble datos)
    {
        Mueble original = buscarMuebleID(id_mueble);

        //Actualizar datos si no estan vacios
        if(Objects.nonNull(datos.getNombre_mueble()) && !"".equalsIgnoreCase(datos.getNombre_mueble()))
        {
            original.setNombre_mueble(datos.getNombre_mueble());
        }

        if(Objects.nonNull(datos.getTipo()) && !"".equalsIgnoreCase(datos.getTipo()))
        {
            original.setTipo(datos.getTipo());
        }

        if(datos.getPrecio_base() > 0)
        {
            original.setPrecio_base(datos.getPrecio_base());
        }

        if(datos.getStock() >= 0)
        {
            original.setStock(datos.getStock());
        }

        if(Objects.nonNull(datos.getEstado()))
        {
            original.setEstado(datos.getEstado());
        }

        if(Objects.nonNull(datos.getTamano()))
        {
            original.setTamano(datos.getTamano());
        }

        if(Objects.nonNull(datos.getMaterial()) && !"".equalsIgnoreCase(datos.getMaterial()))
        {
            original.setMaterial(datos.getMaterial());
        }

        return repositorioMueble.save(original);
    }

    //Activar
    public Mueble activarMueble(int id_mueble)
    {
        Mueble mueble = buscarMuebleID(id_mueble);
        mueble.setEstado(Estado.ACTIVO);

        return repositorioMueble.save(mueble);
    }

    //Desactivar
    public Mueble desactivarMueble(int id_mueble)
    {
        Mueble mueble = buscarMuebleID(id_mueble);
        mueble.setEstado(Estado.INACTIVO);

        return repositorioMueble.save(mueble);
    }

    //Remover
    public void removerMueble(int id_mueble)
    {
        if (!repositorioMueble.existsById(id_mueble))
            throw new RuntimeException("No existe mueble con ID: " + id_mueble);

        repositorioMueble.deleteById(id_mueble);
    }
}