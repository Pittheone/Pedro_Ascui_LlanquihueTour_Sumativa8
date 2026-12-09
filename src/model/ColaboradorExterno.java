/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class ColaboradorExterno extends RecursoAgencia {
    private String empresa;

    public ColaboradorExterno(String empresa) {
        this.empresa = empresa;
    }

    public ColaboradorExterno( String nombre,String empresa) {
        super(nombre);
        this.empresa = empresa;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
    @Override
    public String mostrarResumen() {
        return "[COLABORADOR] Nombre: " + getNombre() + " | Empresa: " + empresa;
    }   
    
}
