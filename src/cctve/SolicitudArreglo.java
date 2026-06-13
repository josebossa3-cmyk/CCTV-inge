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
public class SolicitudArreglo {
    
    private String codInf;
    private LocalDate fechaInforme;
    private String problema;
    private int codigoUrgencia;
    
    private Modem modem;
    private Abonado abonado;
    private VisitaTecnica pedidoVisita;

    public SolicitudArreglo(String codInf, LocalDate fechaInforme, String problema, int codigoUrgencia, Modem modem, Abonado abonado) {
        this.codInf = codInf;
        this.fechaInforme = fechaInforme;
        this.problema = problema;
        this.codigoUrgencia = codigoUrgencia;
        this.modem = modem;
        this.abonado = abonado;
        this.pedidoVisita = pedidoVisita;
    }

    public String getCodInf() {
        return codInf;
    }

    public void setCodInf(String codInf) {
        this.codInf = codInf;
    }

    public LocalDate getFechaInforme() {
        return fechaInforme;
    }

    public void setFechaInforme(LocalDate fechaInforme) {
        this.fechaInforme = fechaInforme;
    }

    public String getProblema() {
        return problema;
    }

    public void setProblema(String problema) {
        this.problema = problema;
    }

    public int getCodigoUrgencia() {
        return codigoUrgencia;
    }

    public void setCodigoUrgencia(int codigoUrgencia) {
        this.codigoUrgencia = codigoUrgencia;
    }

    public Modem getModem() {
        return modem;
    }

    public void setModem(Modem modem) {
        this.modem = modem;
    }

    public Abonado getAbonado() {
        return abonado;
    }

    public void setAbonado(Abonado abonado) {
        this.abonado = abonado;
    }

    public VisitaTecnica getPedidoVisita() {
        return pedidoVisita;
    }

    public void setPedidoVisita(VisitaTecnica pedidoVisita) {
        this.pedidoVisita = pedidoVisita;
    }
    
    public boolean esPendiente(){
        return pedidoVisita == null;
    }
    
    public static void solicitudesSinVisitas(List<SolicitudArreglo>lista){
        System.out.println("-solicitudes sin visita tecnica-");
        for(SolicitudArreglo s : lista){
            if(s.esPendiente())System.out.println(s);
        }
    }
     @Override
    public String toString() {
        return "SolicitudArreglo{cod='" + codInf + "', fecha=" + fechaInforme +
               ", urgencia=" + codigoUrgencia +
               ", modem=" + modem.getSerialnumber() +
               ", abonado=" + abonado.getNombre() +
               ", visita=" + (pedidoVisita == null ? "PENDIENTE" : pedidoVisita.getNroVisita()) + "}";
    }
}
