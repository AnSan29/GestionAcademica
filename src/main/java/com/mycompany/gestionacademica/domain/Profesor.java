/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionacademica.domain;

/**
 *
 * @author Coder
 */
public class Profesor extends Persona {
    
    // atributos propios
    private String especialidad;

    public Profesor(String especialidad, String nombre, int edad) {
        super(nombre, edad);
        
        //validacion para especialidad.
        if(especialidad == null || especialidad.isBlank()){
            throw new IllegalArgumentException("La especialidad no puede estar vacia");
        }
        this.especialidad = especialidad;
    }
    
    //polimorfimo
    @Override
    public void mostrarInfo() {
        System.out.println("Profesor: " + getNombre() + " | Especialidad: " + especialidad);
    }
    
    
    
    
}
