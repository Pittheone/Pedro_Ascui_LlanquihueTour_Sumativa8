/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
    public class Guia extends RecursoAgencia implements Registrable {
    private String especialidad;

    public Guia(String especialidad) {
        this.especialidad = especialidad;
    }

    public Guia(String nombre, String especialidad) {
        super(nombre);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
   
    @Override
    public String mostrarResumen() {
        return "[GUÍA] Nombre: " + getNombre() + " | Especialidad: " + especialidad;
    }   
}
