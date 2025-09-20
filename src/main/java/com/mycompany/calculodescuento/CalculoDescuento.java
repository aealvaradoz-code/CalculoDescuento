package com.mycompany.calculodescuento;

public class CalculoDescuento {

    // Método que calcula el descuento con dos parámetros
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }
    
    // Método sobrecargado que usa un descuento por defecto del 10%
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10);
    }
    
    public static void main(String[] args) {
        double monto1 = 100.0;
        double monto2 = 200.0;
        
        // Llamada con descuento por defecto (10%)
        double descuento1 = calcularDescuento(monto1);
        double totalPagar1 = monto1 - descuento1;
        
        // Llamada con descuento explícito (15%)
        double descuento2 = calcularDescuento(monto2, 15);
        double totalPagar2 = monto2 - descuento2;
        
        // Salida de resultados
        System.out.println("Descuento: " + descuento1);
        System.out.println("Monto final a pagar: " + totalPagar1);
        System.out.println("Descuento: " + descuento2);
        System.out.println("Monto final a pagar: " + totalPagar2);
    }
}
    