package com.evaluacion3.backend.Clases;

public class Variante
{
    private String nombre;
    private int precio_extra;

    //Constructores
    public Variante() {}
    
    public Variante(String nombre, int precio_extra)
    {
        this.nombre = nombre;
        this.precio_extra = precio_extra;
    }

    //#region "Getters"
    public String getNombre() { return nombre; }
    public int getPrecio_extra() { return precio_extra; }
    //#endregion

    //#region "Setters"
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio_extra(int precio_extra) { this.precio_extra = precio_extra; }
    //#endregion
}