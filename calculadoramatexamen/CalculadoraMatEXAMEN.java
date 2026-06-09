

 package com.mycompany.calculadoramatexamen;

public class CalculadoraMatEXAMEN{

    private double numero1;
    private double numero2;

   //Constructor
    public CalculadoraMatEXAMEN() {

        this.numero1 = 0;
        this.numero2 = 0;
    }

   //Ingresar Los numeros
    public void ingresarNumeros(double numero1, double numero2) {

        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    // Suma de los dos numeros
    public double sumar() {
        return numero1 + numero2;

    }

    //Resta de los dos numeros
    public double restar() {
        return numero1 - numero2;
    }

    //Multiplicacion
    public double multiplicar() {
        return numero1 * numero2;
    }

    //division y retornar si divides en cero
    public double dividir() {
        if (numero1 == 0) {
            System.out.println("Error: Nose puede dividir entre cero");
        }
        return numero1 / numero2;
    }
}
    
    
