package com.rrparedes.vehiculos;

public class AutoElectrico extends  Auto{
    private int Autonomia;

    public AutoElectrico(String marca, String placa, int cantidaddePuertas, int autonomia) {
        super(marca, placa, cantidaddePuertas);
        this.Autonomia = autonomia;
    }

    public int getAutonomia() {
        return Autonomia;
    }

    public void setAutonomia(int autonomia) {
        Autonomia = autonomia;
    }

    @Override
    public String toString() {
        return super.toString()+ "Rinde" +this.Autonomia +"Kilometros";
    }


}
