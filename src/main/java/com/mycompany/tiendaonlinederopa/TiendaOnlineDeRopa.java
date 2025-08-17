

package com.mycompany.tiendaonlinederopa;

import java.util.InputMismatchException;
import java.util.Scanner;


public class TiendaOnlineDeRopa {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //obtener la instancia discountManagger
        Singleton discountManager = Singleton.getInstance();
        
        int producto;
        
        
        do{
            
            producto = 0;
            boolean positivo = false;
            boolean entradaValida = false;
            int terceraEdad = 0;
        
            System.out.println("Tienda de productos: ");
            System.out.println("1.- Bluza: $30000");
            System.out.println("2.- Jeans: $25000");
            System.out.println("3.- Poleras: $15000");
            System.out.println("4.- guantes: $5000");
            System.out.println("5.- calzoncillo: $5000");

            System.out.println("Seleccione producto");


            while(!entradaValida){
                System.out.print("Ingresa un numero entero: ");
                try {
                    producto = sc.nextInt();
                    entradaValida = true; 
                } catch (InputMismatchException e) {
                    System.out.println("¡Error! Debes ingresar un número entero.");
                    sc.next(); 
                }
            }

            
            
            switch(producto){
                case 1: 
                    System.out.println("Haz seleccionado bluza: ");
                    System.out.println("usted es de la tercera edad? aplique 1: SI o un 2: NO");

                    while(!positivo){
                        System.out.print("Ingresa un numero entero: ");
                        try {
                            terceraEdad = sc.nextInt();
                            positivo = true; 
                        } catch (InputMismatchException e) {
                            System.out.println("¡Error! Debes ingresar un número entero.");
                            sc.next();
                        }

                        if (terceraEdad == 1){
                            double precioReal = 30000;
                            double descuento = 0.20;
                            double precioFinal = discountManager.aplicarDescuento(precioReal, descuento);

                            System.out.println("Precio Original: $" + precioReal);
                            System.out.println("descuento: 20% ");
                            System.out.println("precio Final: " + precioFinal);
                        }else{
                            System.out.println("no aplica descuento");
                            System.out.println("$30000" );
                        }

                    }
                    break;
                case 2:
                    System.out.println("Haz seleccionado jeans: ");
                    System.out.println("usted es de la tercera edad? aplique 1: SI o un 2: NO");

                    while(!positivo){
                        System.out.print("Ingresa un numero entero: ");
                        try {
                            terceraEdad = sc.nextInt();
                            positivo = true; 
                        } catch (InputMismatchException e) {
                            System.out.println("¡Error! Debes ingresar un número entero.");
                            sc.next();
                        }

                        if (terceraEdad == 1){
                            double precioReal = 25000;
                            double descuento = 0.20;
                            double precioFinal = discountManager.aplicarDescuento(precioReal, descuento);

                            System.out.println("Precio Original: $" + precioReal);
                            System.out.println("descuento: 20% ");
                            System.out.println("precio Final: " + precioFinal);
                        }else{
                            System.out.println("no aplica descuento");
                            System.out.println("$25000" );
                        }

                    }
                    break;
                case 3:
                    System.out.println("Haz seleccionado Poleras: ");
                    System.out.println("usted es de la tercera edad? aplique 1: SI o un 2: NO");

                    while(!positivo){
                        System.out.print("Ingresa un numero entero: ");
                        try {
                            terceraEdad = sc.nextInt();
                            positivo = true; 
                        } catch (InputMismatchException e) {
                            System.out.println("¡Error! Debes ingresar un número entero.");
                            sc.next();
                        }

                        if (terceraEdad == 1){
                            double precioReal = 15000;
                            double descuento = 0.20;
                            double precioFinal = discountManager.aplicarDescuento(precioReal, descuento);

                            System.out.println("Precio Original: $" + precioReal);
                            System.out.println("descuento: 20% ");
                            System.out.println("precio Final: " + precioFinal);
                        }else{
                            System.out.println("no aplica descuento");
                            System.out.println("$15000" );
                        }

                    }
                    break;
                case 4:
                    System.out.println("Haz seleccionado Guantes: ");
                    System.out.println("usted es de la tercera edad? aplique 1: SI o un 2: NO");

                    while(!positivo){
                        System.out.print("Ingresa un numero entero: ");
                        try {
                            terceraEdad = sc.nextInt();
                            positivo = true; 
                        } catch (InputMismatchException e) {
                            System.out.println("¡Error! Debes ingresar un número entero.");
                            sc.next();
                        }

                        if (terceraEdad == 1){
                            double precioReal = 5000;
                            double descuento = 0.20;
                            double precioFinal = discountManager.aplicarDescuento(precioReal, descuento);

                            System.out.println("Precio Original: $" + precioReal);
                            System.out.println("descuento: 20% ");
                            System.out.println("precio Final: " + precioFinal);
                        }else{
                            System.out.println("no aplica descuento");
                            System.out.println("$5000" );
                        }

                    }
                    break;
                case 5:
                    System.out.println("Haz seleccionado Calzoncillos: ");
                    System.out.println("usted es de la tercera edad? aplique 1: SI o un 2: NO");

                    while(!positivo){
                        System.out.print("Ingresa un numero entero: ");
                        try {
                            terceraEdad = sc.nextInt();
                            positivo = true; 
                        } catch (InputMismatchException e) {
                            System.out.println("¡Error! Debes ingresar un número entero.");
                            sc.next();
                        }

                        if (terceraEdad == 1){
                            double precioReal = 5000;
                            double descuento = 0.20;
                            double precioFinal = discountManager.aplicarDescuento(precioReal, descuento);

                            System.out.println("Precio Original: $" + precioReal);
                            System.out.println("descuento: 20% ");
                            System.out.println("precio Final: " + precioFinal);
                        }else{
                            System.out.println("no aplica descuento");
                            System.out.println("$5000" );
                        }

                    }
                    break;
            }            
        }while (producto !=5);

        
    }
}
