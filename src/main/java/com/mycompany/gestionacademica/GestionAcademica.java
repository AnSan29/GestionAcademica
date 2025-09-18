/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionacademica;

import com.mycompany.gestionacademica.domain.Curso;
import com.mycompany.gestionacademica.domain.Estudiante;
import com.mycompany.gestionacademica.domain.Profesor;

/**
 *
 * @author Coder
 */
public class GestionAcademica {

    public static void main(String[] args) {
        
       //Instancias:
        Profesor prof = new Profesor("POO", "Carlos",45);
        Curso curso = new Curso("Programacion Orientada a Objetos", prof, 16);
        
        //Estudiantes:
        Estudiante est1 = new Estudiante("Andres Santoyo", 25, 1, 3);
        // asignar notas;
        est1.setNota(0, 4.0);
        est1.setNota(1,3.0);
        est1.setNota(2,5.0);
        Estudiante est2 = new Estudiante("Mateo Gonzalez", 20, 2, 3);
        est2.setNota(0, 2.0);
        est2.setNota(1,1.0);
        est2.setNota(2,3.5);
        
        // agregar estudiantes al curso.
        curso.agregar(est1);
        curso.agregar(est2);
        
        // listar estudiantes del curso.
        curso.listar();
        System.out.println("Promedio del curso: "+ curso.promedioCurso());
        
        // buscar un estudiante
        Estudiante buscado = (Estudiante) curso.buscar(1);
        
        if(buscado != null) buscado.mostrarInfo();
    }
}
