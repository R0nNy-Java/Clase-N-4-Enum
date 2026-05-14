package com.rrparedes.vehiculos;

public class Motos extends Vehiculo {
    private String TipoMoto;

    public Motos(String marca, String placa, String tipoMoto) {
        super(marca, placa); //se esta apuntando a la clase del Vehiculo
        TipoMoto = tipoMoto;
    }

    public String getTipoMoto() {
        return TipoMoto;
    }

    public void setTipoMoto(String tipoMoto) {
        TipoMoto = tipoMoto;
    }

    @Override
    public String toString() {
        return super.toString() +this.TipoMoto;
    }
}
