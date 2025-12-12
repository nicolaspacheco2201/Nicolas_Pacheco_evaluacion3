package com.evaluacion3.backend.Patrones;

import com.evaluacion3.backend.DBMueble.Mueble;

public interface EstrategiaPrecio
{
    int CalcularPrecio(Mueble Mueble);
}