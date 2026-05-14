package com.rrparedes.vehiculos;

public class Auto extends Vehiculo{
    private int CantidaddePuertas;

    public Auto(String marca, String placa, int cantidaddePuertas) {
        super(marca, placa);
        CantidaddePuertas = cantidaddePuertas;
    }

    public int getCantidaddePuertas() {
        return CantidaddePuertas;
    }

    public void setCantidaddePuertas(int cantidaddePuertas) {
        CantidaddePuertas = cantidaddePuertas;
    }


    @Override
    public String toString() {
        return super.toString() +this.CantidaddePuertas + "Puertas";
    }


}
