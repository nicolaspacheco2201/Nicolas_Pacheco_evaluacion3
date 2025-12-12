package com.evaluacion3.backend.Patrones;

import com.evaluacion3.backend.DBMueble.Estado;
import com.evaluacion3.backend.DBMueble.Mueble;
import com.evaluacion3.backend.DBMueble.Tamano;

public class CreacionMesa implements CreacionMueble
{
    @Override
    public Mueble crearMueble()
    {
        return new Mueble("Mesa", "Tradicional", 25000, 8, Estado.ACTIVO, Tamano.MEDIANO, "Madera");
    }
}