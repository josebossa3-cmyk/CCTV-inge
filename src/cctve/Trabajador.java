/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cctve;

/**
 *
 * @author JoseBossa
 */
public class Trabajador {

    private int id;
    private String nombre;
    String puesto;
    private boolean libre;
    private Cuadrilla cuadrillaActual;

    public Trabajador(int id, String nombre, String puesto) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.libre = libre;
        this.cuadrillaActual = cuadrillaActual;
    }
    
   

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public boolean isLibre() {
        return libre;
    }

    public void setLibre(boolean libre) {
        this.libre = libre;
    }

    public Cuadrilla getCuadrillaActual() {
        return cuadrillaActual;
    }

    public void setCuadrillaActual(Cuadrilla cuadrillaActual) {
        this.cuadrillaActual = cuadrillaActual;
    }

   

    public void asignarACuadrilla(Cuadrilla c) {
        this.cuadrillaActual = c;
        this.libre = false;
    }

    public void liberar() {
        this.cuadrillaActual = null;
        this.libre = true;
    }

    @Override
    public String toString() {
        return "Trabajador{id=" + id + ", nombre='" + nombre +
               "', puesto='" + puesto + "', libre=" + libre + "}";
    }
}

