/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication4;

/**
 *
 * @author Daniela Nahir Romero
 */
public class Empleado { 
    
    private static int totalEmpleados;
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    
    public Empleado(String nombre, String puesto){
        totalEmpleados++;
        this.id = totalEmpleados;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 850000; //establecemos por defecto salario minimo.      
    }

    public Empleado(int id, String nombre, String puesto, double salario){
        totalEmpleados++;
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario; 
    }
    
    public static int mostrarTotalEmpleados(){
        return Empleado.totalEmpleados;
    }
    
    
    public void actualizarSalario(double porcentaje) {
        this.salario *= (1 + porcentaje / 100);
    }

    public void actualizarSalario(int monto) {
        this.salario += monto;
    }
    
    @Override
    public String toString(){
           return "id: "+this.id+", nombre: "+this.nombre+", puesto: "+this.puesto+", salario: "+this.salario;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
}
