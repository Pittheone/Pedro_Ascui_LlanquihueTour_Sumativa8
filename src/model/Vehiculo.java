/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class Vehiculo extends RecursoAgencia implements Registrable {
    private String modelo;
    private int capacidad;

    public Vehiculo(String modelo, int capacidad) {
        this.modelo = modelo;
        this.capacidad = capacidad;
    }

    public Vehiculo(String modelo, int capacidad, String nombre) {
        super(nombre);
        this.modelo = modelo;
        this.capacidad = capacidad;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] Modelo: " + modelo + " | Capacidad: " + capacidad + " pasajeros";
    }
    
}
