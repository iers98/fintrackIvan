package com.ivan.fintrack.practica.semana01;

public class Variables {
    /*
    Gasto: Supermercado
    Monto (centavos): 85050
    Categoría: Comida
    ¿Es fijo?: false 
    */
    public static void main(String[] args) {
        // Declaración de variables
        String gasti = "Supermercado";
        long centavos = 85050L;
        String categoria = "Comida";
        boolean esFijo = false;

        // Impresión de variables
        System.out.println("Gasto: " + gasti);
        System.out.println("Monto (centavos): " + centavos);
        System.out.println("Categoría: " + categoria);
        System.out.println("Es fijo: " + esFijo);

        //Intercambiar valores
        //saldoA = 1000L; y long saldoB = 2500L;
        long saldoA = 1000L;
        long saldoB = 2500L;
        System.out.println("Saldo A: " + saldoA);
        System.out.println("Saldo B: " + saldoB);
        long temp = saldoA;
        saldoA = saldoB;
        saldoB = temp;
        System.out.println("Saldo A: " + saldoA);
        System.out.println("Saldo B: " + saldoB);

        int a = 10;
        int b = a;
        a = 20;
        System.out.println(a); // 20
        System.out.println(b); // 10
        System.out.println("Total: " + a + b); // 2010
        System.out.println("Total: " + (a + b));  //30

    }
}
