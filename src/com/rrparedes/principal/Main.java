package com.rrparedes.principal;
import com.rrparedes.vehiculos.Auto;
import com.rrparedes.vehiculos.AutoElectrico;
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

        Auto a1 = new Auto("BMW", "XDX2231", 2);
        System.out.println("a1 = " + a1.toString());


        AutoElectrico ae1 = new AutoElectrico("byd", "xtz2211", 5, 200);
        System.out.println("ae = " + ae1.toString());


    }
}
