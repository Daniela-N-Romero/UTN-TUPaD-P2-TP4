/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication4;

/**
 *
 * @author Daniela Nahir Romero
 */
public class main {


    public static void main(String[] args) {
        
        Empleado empleado1 = new Empleado("Javier", "Ayudante");
        Empleado empleado2 = new Empleado(33548679,"Lucas", "Plomero", 1200000);
        Empleado empleado3 = new Empleado(33548679,"Nixson", "Oficial", 1400000); 
        Empleado empleado4 = new Empleado("Santiago", "Pintor");
        
        System.out.println("Información del empleado 1:\n"+empleado1);
        System.out.println("Información del empleado 2:\n"+empleado2);  
        System.out.println("Información del empleado 3:\n"+empleado3);
        System.out.println("Información del empleado 4:\n"+empleado4+"\n");
        
        empleado1.actualizarSalario(18.00);
        empleado2.actualizarSalario(100000);
        
        System.out.println("Información actalizada del empleado 1:\n"+empleado1);
        System.out.println("Información actalizada del empleado 2:\n"+empleado2+"\n");
        
        System.out.print("Total de empleados creados: " + Empleado.mostrarTotalEmpleados()+"\n");
        
        System.out.println("");
    }
    
}
