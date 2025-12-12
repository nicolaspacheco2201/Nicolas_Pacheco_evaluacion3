package com.evaluacion3.backend.ControlServicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evaluacion3.backend.Clases.Cotizacion;
import com.evaluacion3.backend.Clases.Item;
import com.evaluacion3.backend.DBMueble.Mueble;
import com.evaluacion3.backend.DBMueble.ServicioMueble;

@Service

//Clase
public class ServicioCotizacion
{
    @Autowired
    ServicioMueble servicioMueble;

    public void confirmarCotizacion(Cotizacion cotizacion) throws Exception
    {
        //revisa que el stock sea suficiente
        for(Item item : cotizacion.getItems())
        {
            Mueble mueble = servicioMueble.buscarMuebleID(item.getMueble().getid_mueble());

            if(mueble.getStock() < item.getCantidad())
            {
                throw new Exception("Stock insuficiente");
            }
        }

        //Actualiza la base de datos con el nuevo stock
        for(Item item : cotizacion.getItems())
        {
            Mueble mueble = servicioMueble.buscarMuebleID(item.getMueble().getid_mueble());
            
            mueble.setStock(mueble.getStock() - item.getCantidad());
            servicioMueble.actualizarMueble(mueble.getid_mueble(), mueble);
        }
    }
}