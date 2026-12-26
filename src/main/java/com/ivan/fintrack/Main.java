package com.ivan.fintrack;

/**
 * Punto de entrada de FinTrack.
 * Esta clase solo comprueba que el proyecto compila y se ejecuta.
 * La aplicación se construye paso a paso en los planes semanales.
 */
public class Main {

    public static void main(String[] args) {
        //Imprime los separadores ==
        System.out.println("=====================================");
        //Imprime el nombre de la aplicación y la versión
        System.out.println("\t FinTrack v0.1");
        //Imprime el eslogan de la aplicación
        System.out.println("\tTu dinero bajo control");
        System.out.println("=====================================");

        String titular = "Ana López";
        String cuenta = "FT-0001";
        long saldo = 150075L;
        Boolean activa = true;

        System.out.println("Titular: " + titular);
        System.out.println("Cuenta: " + cuenta);
        System.out.println("Saldo (centavos): " + saldo);
        System.out.println("Activa: " + activa);

    }
}
