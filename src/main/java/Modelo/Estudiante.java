/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juank
 */
public class Estudiante extends Persona {

    public Estudiante(int identificacion, String nombre, String direccion, int telefono, int nacimiento){
        super(identificacion, nombre, direccion, telefono, nacimiento);
    }

    @Override
    public String toString(){
        return "=== Estudiante ===\n" + super.toString();
    }
}

