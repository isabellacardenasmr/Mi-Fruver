//ANALISIS
//Descripçion: La calculadora debera pedirle dos numeros al usuario y con esos dos numeros realizar suma, resta, multiplicacion, division y modulo.
//Entradas: 2, numero 1 y numero 2, ambos iingresados por el usaurio.
//Salidas: 5, una por cada resulatdo de la operacion aritmetica.

import java.util.Scanner;

public class Fruver {
    public static void main(String[]args){

    
       final double PRECIO_BANANO = 800;
       final double PRECIO_MANZANA = 1000;

        Scanner entrada = new Scanner(System.in);


        System.out.println("Ingresa la cantidad de manzanas que compraste: ");
        int cantidadmanzanas = entrada.nextInt();

        System.out.println("Ingresa la cantidad de bananos que compraste: ");
        int cantidadbananos = entrada.nextInt();

        double subtotalManzanas = multiplicar(cantidadmanzanas, PRECIO_MANZANA);
        double subtotalBananos = multiplicar(cantidadbananos, PRECIO_BANANO);

        double totalsub = sumar(subtotalBananos, subtotalManzanas);

        double descuento10 = multiplicar (totalsub, 0.10);

        double totalFinal = restar (totalsub, descuento10);

       System.out.println("El subtotal de manzanas es:" + subtotalManzanas);
       System.out.println("El subtotal de bananos es: " + subtotalBananos);
       System.out.println("El total de la compra en subtotales es: " + totalsub);
       System.out.println("El resultado de aplicar el descuento es: " + descuento10);
       System.out.println("El total final de la compra es: " + totalFinal);

   }

    public static double sumar(double a, double b){
       double suma = a + b;
       return suma;

    }
    
    public static double restar(double a, double b){
       double resta = a - b;
       return resta;
    }

    public static double multiplicar(double a, double b){
       double multiplicacion = a * b;
       return multiplicacion;
    }

    
}