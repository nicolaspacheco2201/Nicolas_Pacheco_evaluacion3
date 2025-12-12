package com.evaluacion3.backend.Patrones;

import java.util.ArrayList;
import java.util.List;

import com.evaluacion3.backend.Clases.Variante;
import com.evaluacion3.backend.DBMueble.Mueble;

public class PrecioVariante implements EstrategiaPrecio
{
    private List<Variante> variantes = new ArrayList<>();

    public PrecioVariante(List<Variante> variantes)
    {
        this.variantes = variantes;
    }

    @Override
    public int CalcularPrecio(Mueble mueble)
    {
        int total = mueble.getPrecio_base();

        for(Variante variante : variantes)
        {
            total += variante.getPrecio_extra();
        }

        return total;
    }
}