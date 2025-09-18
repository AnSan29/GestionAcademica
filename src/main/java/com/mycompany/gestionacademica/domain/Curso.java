/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionacademica.domain;

/**
 *
 * @author Coder
 */
public class Curso implements Gestionable {
    
    // atributos propios
    private String nombreCurso;
    private Profesor profesor;
    private Estudiante[] estudiantes;
    private int contador;
    
    public Curso(String nombreCurso, Profesor profesor, int capacidad){ // capacidad es la cantidad de estudiantes que pueden inscribirse
        
        //validacion para nombreCurso.
        if(nombreCurso == null || nombreCurso.isBlank()){
            throw new IllegalArgumentException("El nombre del curso no puede estar vacio");
        }
        //validacion para controlar capacidad tolerada.
        if(capacidad <= 0 && capacidad > 30){
            throw new IllegalArgumentException("La capacidad de estudiantes debe estar en el rango de 0 a 30");
        }
        
        //declaracion de variable
        this.nombreCurso = nombreCurso;
        this.profesor = profesor;
        this.estudiantes = new Estudiante[capacidad];
        this.contador = 0;
    }

    
    // inicio de: Metodos de interface Gestionable
    @Override
    public void agregar(Object o) {
        if(o instanceof Estudiante){
            if(contador < estudiantes.length){
                estudiantes[contador++] = (Estudiante) o;
            }
        }
    }

    @Override
    public void listar() {
        System.out.println("Curso: "+ nombreCurso);
        profesor.mostrarInfo();
        for (int i=0; i<contador; i++){
            estudiantes[i].mostrarInfo();
        }
    }

    @Override
    public Object buscar(int id) {
       for(int i=0; i<contador; i++){
           if(estudiantes[i].getId() == id) return estudiantes[i];
       }
       return null;
    }
    // fin de: Metodos de interface Gestionable
    
    
    //metodo propio de curso
    public double promedioCurso(){
        double suma = 0;
        for(int i=0; i<contador; i++){
            suma += estudiantes[i].calcularPromedio(); // suma todos los promedio de los estudiantes
        }
        return contador > 0 ? suma /contador: 0;
    }
}
