/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionacademica.domain;

/**
 *
 * @author Coder
 */
abstract class Persona {
    
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        //validacion de variables antes de definirlas.
        if(nombre == null || nombre.isBlank() ){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if(edad <= 0 && edad >= 100){
            throw new IllegalArgumentException("Debe ingresar una edad valida (entre 0 y 100 años)");
        }
        
        // definicion de variables
        this.nombre = nombre;
        this.edad = edad;
    }
    
    // metodos obtenedores
    public String getNombre(){
        return this.nombre;
    }
    
    public int getEdad(){
        return this.edad;
    }
    
    public abstract void mostrarInfo();
    
    
}
