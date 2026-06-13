/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cctve;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author JoseBossa
 */
public class DepartamentoProblemasTecnicos {
    private String nombre;
    private String responsable;
    private String telefono;
    private List<Abonado>abonados;
    private List<Modem>modems;
    private List<SolicitudArreglo> solicitudes;
    private List<Cuadrilla>cuadrillas;

    public DepartamentoProblemasTecnicos(String nombre, String responsable, String telefono, List<Abonado> abonados, List<Modem> modems, List<SolicitudArreglo> solicitudes, List<Cuadrilla> cuadrillas) {
        this.nombre = nombre;
        this.responsable = responsable;
        this.telefono = telefono;
        this.abonados = abonados;
        this.modems = modems;
        this.solicitudes = solicitudes;
        this.cuadrillas = cuadrillas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Abonado> getAbonados() {
        return abonados;
    }

    public void setAbonados(List<Abonado> abonados) {
        this.abonados = abonados;
    }

    public List<Modem> getModems() {
        return modems;
    }

    public void setModems(List<Modem> modems) {
        this.modems = modems;
    }

    public List<SolicitudArreglo> getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(List<SolicitudArreglo> solicitudes) {
        this.solicitudes = solicitudes;
    }

    public List<Cuadrilla> getCuadrillas() {
        return cuadrillas;
    }

    public void setCuadrillas(List<Cuadrilla> cuadrillas) {
        this.cuadrillas = cuadrillas;
    }
    
    public Abonado buscarORegistrarAbonado(String nombre, String celular, String mail, Domicilio domicilio, String medioRegistro) {
        for (Abonado a : abonados) {
            if (a.getNombre().equalsIgnoreCase(nombre)) return a;
        }
        Abonado nuevo = new Abonado(nombre, celular, mail, domicilio, medioRegistro);
        abonados.add(nuevo);
        System.out.println("Nuevo abonado registrado: " + nuevo);
        return nuevo;
    }
    
    
    public SolicitudArreglo recibirDenuncia(Abonado abonado, Modem modem,String problema, int urgencia, String codInf) {
        SolicitudArreglo pendiente = abonado.buscarSolicitudPendiente(modem);
        if (pendiente != null) {
            System.out.println("Ya existe solicitud " + pendiente.getCodInf() +" creada el " + pendiente.getFechaInforme() +". Notificando a " + abonado.getMail());
            return pendiente;
        }
    SolicitudArreglo nueva = new SolicitudArreglo(
            codInf, LocalDate.now(), problema, urgencia, modem, abonado
        );
    solicitudes.add(nueva);
        abonado.addSolicitud(nueva);
        modem.addSolicitud(nueva);
        modem.MarcarRoto();
        System.out.println("Solicitud generada: " + nueva);
        return nueva;
    }

     private Cuadrilla buscarCuadrillaDisponible() {
    for (Cuadrilla c : cuadrillas) {
            if (c.getLider().isLibre()) return c;
        }
        return null;
    }
   
     public VisitaTecnica generarVisitaTecnica(SolicitudArreglo solicitud,int nroVisita, String ubicacion, String tamanio) {
        Cuadrilla cuadrilla = buscarCuadrillaDisponible();
        if (cuadrilla == null) {
            System.out.println("No hay cuadrillas disponibles.");
            return null;
        }
        VisitaTecnica visita = new VisitaTecnica(
            nroVisita, ubicacion, tamanio, LocalDate.now(), solicitud, cuadrilla
        );
        System.out.println("Visita técnica " + nroVisita +" generada - Cuadrilla " + cuadrilla.getNroCuadrilla());
        return visita;
    }

   public void listadoAbonados(){ 
       Abonado.listadoAbonados(abonados); 
   }
    public void informesSolicitudesPorMarca(){ 
        Modem.informesSolicitudesPorMarca(modems); 
    }
    public void solicitudesSinVisita()       { 
        SolicitudArreglo.solicitudesSinVisitas(solicitudes); 
    }
    public void visitasPorCuadrilla()        { 
        Cuadrilla.visitasPorCuadrilla(cuadrillas); }
    public void trabajadoresPorCuadrilla()   { 
        Cuadrilla.trabajadoresPorCuadrilla(cuadrillas); 
    }

    @Override
    public String toString() {
        return "DPT{responsable='" + responsable + "', solicitudes=" + solicitudes.size() + "}";
    }
}
