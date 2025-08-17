
package com.mycompany.tiendaonlinederopa;


public class Singleton {
    
    //instancia unica de singleton
    
    private static Singleton instance;
    
    //constructor privado para evitar instancias externas
    
    private Singleton(){
        System.out.println("DiscountManager Creado");
    }
    
    //metodo publico para tener una instancia unica
    
    public static Singleton getInstance(){
        if (instance == null){
            instance = new Singleton();
        }
        return instance;
    }
    
    //metodo para aplicar descuento
    
    public double aplicarDescuento(double precioReal, double descuento){
        return precioReal - (precioReal * descuento);
    }
    
}
