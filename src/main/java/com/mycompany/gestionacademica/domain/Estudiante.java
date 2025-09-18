/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionacademica.domain;

/**
 *
 * @author Coder
 */
public class Estudiante extends Persona{
    
    // atributos propios:
    private int id;
    private double[] notas;
    
    public Estudiante (String nombre, int edad, int id, int numNotas){
        super(nombre, edad);
        this.id = id;
        this.notas = new double[numNotas];
    }
    
    // metodos.
    
    // asignar notas puesto a puesto
    public void setNota(int index, double nota){
        if(index >= 0 && index <= notas.length){
            notas[index] = nota;
        }
    }
    
    // calular promedio de estudiante
    public double calcularPromedio(){
        double suma = 0;
        
        // iteramos en notas y acumulamos valor en suma.
        for(double n: notas) suma += n;
        
        // retornamos promedio.
        return notas.length > 0 ? suma / notas.length : 0;
    }
    
    //obtener id
    public int getId(){return this.id;}

    // polimorfismo
    @Override
    public void mostrarInfo() {
       System.out.println("Estudiante "+ getNombre() +" (ID: )"+ id + "), Promedio: "+ calcularPromedio());
    }
}
