package com.evaluacion3.backend.Clases;

import com.evaluacion3.backend.DBMueble.Mueble;

public class Item
{
    private Mueble mueble;
    private Variante variante;
    private int cantidad;

    //Constructores
    public Item() {}

    public Item(Mueble mueble, Variante variante, int cantidad)
    {
        this.mueble = mueble;
        this.variante = variante;
        this.cantidad = cantidad;
    }

    public Item(Mueble mueble, int cantidad)
    {
        this.mueble = mueble;
        this.cantidad = cantidad;
    }

    //#region "Getters"
    public Mueble getMueble() { return mueble; }
    public Variante getVariante() { return variante; }
    public int getCantidad() { return cantidad; }
    //#endregion

    //#region "Setters"
    public void setMueble(Mueble mueble) { this.mueble = mueble; }
    public void setVariante(Variante variante) { this.variante = variante; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    //#endregion

    //Obten el subtotal
    public int getSubtotal()
    {
        int precio = mueble.getPrecio_base();

        if(variante != null)
        {
            precio += variante.getPrecio_extra();
        }

        return precio * cantidad;
    }
}