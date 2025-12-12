package com.evaluacion3.backend.Patrones;

import com.evaluacion3.backend.DBMueble.Estado;
import com.evaluacion3.backend.DBMueble.Mueble;
import com.evaluacion3.backend.DBMueble.Tamano;

public class CreacionSillon implements CreacionMueble
{
    @Override
    public Mueble crearMueble()
    {
        return new Mueble("Sillon", "Tres Cuerpos", 40000, 5, Estado.ACTIVO, Tamano.GRANDE, "Madera y tela");
    }
}