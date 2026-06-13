/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cctve;

import java.time.LocalDate;

/**
 *
 * @author JoseBossa
 */
public class VisitaTecnica {
    
    private int nroVisita;
    private String ubicacion;
    private String tamanio;
    private LocalDate fechaCreacion;
    private LocalDate fechaReparacion;
    private String observaciones;
    private SolicitudArreglo solicitudArreglo;
    private Cuadrilla cuadrilla;

    public VisitaTecnica(int nroVisita, String ubicacion, String tamanio, LocalDate fechaCreacion, SolicitudArreglo solicitudArreglo, Cuadrilla cuadrilla) {
        this.nroVisita = nroVisita;
        this.ubicacion = ubicacion;
        this.tamanio = tamanio;
        this.fechaCreacion = fechaCreacion;
        this.fechaReparacion = fechaReparacion;
        this.observaciones = observaciones;
        this.solicitudArreglo = solicitudArreglo;
        this.cuadrilla = cuadrilla;
    }

    public int getNroVisita() {
        return nroVisita;
    }

    public void setNroVisita(int nroVisita) {
        this.nroVisita = nroVisita;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDate getFechaReparacion() {
        return fechaReparacion;
    }

    public void setFechaReparacion(LocalDate fechaReparacion) {
        this.fechaReparacion = fechaReparacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public SolicitudArreglo getSolicitudArreglo() {
        return solicitudArreglo;
    }

    public void setSolicitudArreglo(SolicitudArreglo solicitudArreglo) {
        this.solicitudArreglo = solicitudArreglo;
    }

    public Cuadrilla getCuadrilla() {
        return cuadrilla;
    }

    public void setCuadrilla(Cuadrilla cuadrilla) {
        this.cuadrilla = cuadrilla;
    }
    
    
    
    public boolean estaCompletada(){
        return fechaReparacion !=null;
    }
    
    public void imprimir(){
        
        System.out.println("-------- ");
        System.out.println(" VISITA TÉCNICA Nro = " + nroVisita);
        System.out.println(" Ubicación : " + tamanio);
        System.out.println(" Creada : " + fechaCreacion);
        System.out.println(" Reparada: " + (fechaReparacion != null ? fechaReparacion : "PENDIENTE"));
        System.out.println(" Observaciones: " + observaciones);
        System.out.println(" Solicitud: " + solicitudArreglo.getCodInf());
        System.out.println(" Cuadrilla: #" + cuadrilla.getNroCuadrilla());
        System.out.println("Líder: " + cuadrilla.getLider().getNombre());
        for (Trabajador t : cuadrilla.getAuxiliares()) {
            System.out.println("Aux: " + t.getNombre());
        }
    }
      public void enviarMailAbonado(){
          String mail = solicitudArreglo.getAbonado().getMail();
          System.out.println("enviado vista tecnica nro " + nroVisita + "al mail: " + mail);
      }
      @Override
    public String toString() {
        return "VisitaTecnica{nro=" + nroVisita + ", ubicacion='" + ubicacion +
               "', completada=" + estaCompletada() + "}";
    }
}
