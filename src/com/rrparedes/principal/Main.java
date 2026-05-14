package com.rrparedes.principal;
import com.rrparedes.vehiculos.Motos;
import com.rrparedes.vehiculos.Vehiculo;

public class Main {
    static void main() {
        //Clase Padre
        Vehiculo v1 = new Vehiculo("Toyota", "sss123");
        //Clase Hija
        Motos m1 = new Motos("ktm", "xx123", "enduro");

        System.out.println("v1 = " + v1.toString());
        System.out.println("m1 = " + m1.toString());





    }
}
