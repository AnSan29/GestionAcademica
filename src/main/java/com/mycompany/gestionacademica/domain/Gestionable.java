/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionacademica.domain;

/**
 *
 * @author Coder
 */
interface Gestionable {
    void agregar(Object o);
    void listar();
    Object buscar(int id);
}
