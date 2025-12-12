package com.evaluacion3.backend.ControlServicio;

import java.util.List;

import org.springframework.stereotype.Service;

import com.evaluacion3.backend.Clases.Variante;
import com.evaluacion3.backend.DBMueble.Mueble;
import com.evaluacion3.backend.Patrones.EstrategiaPrecio;
import com.evaluacion3.backend.Patrones.PrecioNormal;
import com.evaluacion3.backend.Patrones.PrecioVariante;

@Service

//Clase
public class ServicioPrecio
{
    public int CalcularPrecio(Mueble mueble, List<Variante> variantes)
    {
        EstrategiaPrecio estrategia;

        if(variantes == null || variantes.isEmpty())
        {
            estrategia = new PrecioNormal();
        }
        else
        {
            estrategia = new PrecioVariante(variantes);
        }

        return estrategia.CalcularPrecio(mueble);
    }
}