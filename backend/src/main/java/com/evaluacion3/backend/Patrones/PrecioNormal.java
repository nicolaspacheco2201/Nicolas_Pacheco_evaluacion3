package com.evaluacion3.backend.Patrones;

import com.evaluacion3.backend.DBMueble.Mueble;

public class PrecioNormal implements EstrategiaPrecio
{
    @Override
    public int CalcularPrecio(Mueble mueble)
    {
        return mueble.getPrecio_base();
    }
}