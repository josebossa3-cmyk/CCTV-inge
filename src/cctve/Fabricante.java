/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cctve;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JoseBossa
 */
public class Fabricante {
    
    private String nombre;
    private String pais;
    private String contacto;
    private String urlPortal;
    private List<Modem>modems;

    public Fabricante(String nombre, String pais, String contacto, String urlPortal) {
        this.nombre = nombre;
        this.pais = pais;
        this.contacto = contacto;
        this.urlPortal = urlPortal;
        this.modems = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getUrlPortal() {
        return urlPortal;
    }

    public void setUrlPortal(String urlPortal) {
        this.urlPortal = urlPortal;
    }

    public List<Modem> getModems() {
        return modems;
    }

    public void setModems(List<Modem> modems) {
        this.modems = modems;
    }
    
    public void addModem(Modem m){
        modems.add(m);
    }
    public void enviarActualizaciones(String nuevaVersion, LocalDate fecha) {
        System.out.println("Fabricante " + nombre + " enviando actualización v" + nuevaVersion);
        for (Modem m : modems) {
            if (m.getDocDriversl()   != null) m.getDocDriversl().actualizarContenido(nuevaVersion, fecha);
            if (m.getDocRefaccion() != null) m.getDocRefaccion().actualizarContenido(nuevaVersion, fecha);
        }
    }
    
    @Override
    public String toString() {
        return "Fabricante{nombre='" + nombre + "', pais='" + pais + "', modems=" + modems.size() + "}";
    }
}
