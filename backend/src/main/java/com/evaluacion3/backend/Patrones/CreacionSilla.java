package com.evaluacion3.backend.Patrones;

import com.evaluacion3.backend.DBMueble.Estado;
import com.evaluacion3.backend.DBMueble.Mueble;
import com.evaluacion3.backend.DBMueble.Tamano;

public class CreacionSilla implements CreacionMueble
{
    @Override
    public Mueble crearMueble()
    {
        return new Mueble("Silla", "Tradicional", 15000, 10, Estado.ACTIVO, Tamano.PEQUEÑO, "Madera");
    }
}