package com.evaluacion3.backend.Clases;

import java.util.ArrayList;
import java.util.List;

public class Cotizacion
{
    private final List<Item> items = new ArrayList<>();

    //Getter
    public List<Item> getItems() { return items; }

    //Ingresa un item
    public void ingresarItem(Item item)
    {
        items.add(item);
    }

    //Calcula el total
    public int getTotal()
    {
        return items.stream().mapToInt(Item::getSubtotal).sum();
    }
}