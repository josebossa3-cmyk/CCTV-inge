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
public abstract class Documento {
    private String codigoDoc;
    private String titulo;
    private LocalDate fechaEmision;
    private String version;
    private Modem modem;

    public Documento(String codigoDoc, String titulo, LocalDate fechaEmision, String version, Modem modem) {
        this.codigoDoc = codigoDoc;
        this.titulo = titulo;
        this.fechaEmision = fechaEmision;
        this.version = version;
        this.modem = modem;
    }

    public String getCodigoDoc() {
        return codigoDoc;
    }

    public void setCodigoDoc(String codigoDoc) {
        this.codigoDoc = codigoDoc;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Modem getModem() {
        return modem;
    }

    public void setModem(Modem modem) {
        this.modem = modem;
    }
    
    public abstract void actualizarContenido(String nuevaVersion , LocalDate fecha);

    @Override
    public String toString() {
        return "Documento{" + "codigoDoc=" + codigoDoc + ", titulo=" + titulo + ", fechaEmision=" + fechaEmision + ", version=" + version + ", modem=" + modem + '}';
    }
    
    
}
