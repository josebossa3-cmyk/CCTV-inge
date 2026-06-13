/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cctve;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JoseBossa
 */
public class Abonado {
    
    private String nombre;
    private String celular;
    private String mail;
    private String medioRegistro;
    private DebitoAutomatico debitoAutomatico;
    private Domicilio domicilio;
    private List<SolicitudArreglo> solicitudes = new ArrayList<>();

    public Abonado(String nombre, String celular, String mail, Domicilio domicilio, String medioRegistro) {
        this.nombre = nombre;
        this.celular = celular;
        this.mail = mail;
        this.medioRegistro = medioRegistro;
        this.domicilio = domicilio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getMedioRegistro() {
        return medioRegistro;
    }

    public void setMedioRegistro(String medioRegistro) {
        this.medioRegistro = medioRegistro;
    }

    public DebitoAutomatico getDebitoAutomatico() {
        return debitoAutomatico;
    }

    public void setDebitoAutomatico(DebitoAutomatico debitoAutomatico) {
        this.debitoAutomatico = debitoAutomatico;
    }

    public Domicilio getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Domicilio domicilio) {
        this.domicilio = domicilio;
    }

   public List<SolicitudArreglo> getSolicitudes() {
         return solicitudes;
}

    public void setSolicitudes(List solicitudes) {
        this.solicitudes = solicitudes;
    }
    
    public void addSolicitud(SolicitudArreglo s ){
        solicitudes.add(s);
    }
    
    public void suscribirDebitoAutomatico(DebitoAutomatico d){
        this.debitoAutomatico = d ;
    }
     public SolicitudArreglo buscarSolicitudPendiente(Modem modem){
         for(SolicitudArreglo s : solicitudes){
             if(s.getModem().equals(modem)&& s.getPedidoVisita()== null){
                 return s;
             }
         }
         return null;
     }
     public static void listadoAbonados(List<Abonado>lista){
         System.out.println("-Listado De Abonados-");
         for(Abonado a : lista){
             System.out.println(a);
         }
     }

    @Override
    public String toString() {
        return "Abonado{nombre='" + nombre + "', celular='" + celular +
               "', mail='" + mail + "', domicilio=" + domicilio + "}";
    }
     
}
