package com.evaluacion3.backend.DBMueble;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mueble")

//Clase
public class Mueble
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_mueble;
    private String nombre_mueble;
    private String tipo;
    private int precio_base;
    private int stock;
    @Enumerated(EnumType.STRING)
    private Estado estado;
    @Enumerated(EnumType.STRING)
    private Tamano tamano;
    private String material;

    //Constructores
    public Mueble() {}
    
    public Mueble(String nombre_mueble, String tipo, int precio_base, int stock, Estado estado, Tamano tamano, String material)
    {
        this.nombre_mueble = nombre_mueble;
        this.tipo = tipo;
        this.precio_base = precio_base;
        this.stock = stock;
        this.estado = estado;
        this.tamano = tamano;
        this.material = material;
    }

    @Override
    public String toString()
    {
        String string = id_mueble + "\n"
        + nombre_mueble + "\n"
        + tipo + "\n"
        + precio_base + "\n"
        + stock + "\n"
        + estado + "\n"
        + tamano + "\n"
        + material + "\n";
        
        return string;
    }

    //#region "Getters"
    public int getid_mueble() { return id_mueble; }
    public String getNombre_mueble() { return nombre_mueble; }
    public String getTipo() { return tipo; }
    public int getPrecio_base() { return precio_base; }
    public int getStock() { return stock; }
    public Estado getEstado() { return estado; }
    public Tamano getTamano() { return tamano; }
    public String getMaterial() { return material; }
    //#endregion

    //#region "Setters"
    public void setid_mueble(int id_mueble) { this.id_mueble = id_mueble; }
    public void setNombre_mueble(String nombre_mueble) { this.nombre_mueble = nombre_mueble; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setPrecio_base(int precio_base) { this.precio_base = precio_base; }
    public void setStock(int stock) { this.stock = stock; }
    public void setEstado(Estado estado) { this.estado = estado; }
    public void setTamano(Tamano tamano) { this.tamano = tamano; }
    public void setMaterial(String material) { this.material = material; }
    //#endregion
}