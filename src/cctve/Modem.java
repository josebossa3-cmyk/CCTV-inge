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
public class Modem {
     
    private String serialNumber;
    private String marca;
    private double velocidad;
    private int puertosEthernet;
    private boolean puertoCoaxial;
    private String protocoloRed;
    private int nroLEDs;
    private boolean firewall;
    private String estado;
    
    private RefaccionHardware docRefaccion;
    private DescargaDrivers docDrivers;

    private List<SolicitudArreglo> solicitudes = new ArrayList<>();

    public Modem(String serialNumber, String marca, double velocidad, int puertosEthernet, boolean puertoCoaxial, String protocoloRed, int nroLEDs, boolean firewall) {
        this.serialNumber = serialNumber;
        this.marca = marca;
        this.velocidad = velocidad;
        this.puertosEthernet = puertosEthernet;
        this.puertoCoaxial = puertoCoaxial;
        this.protocoloRed = protocoloRed;
        this.nroLEDs = nroLEDs;
        this.firewall = firewall;
        this.estado = "Nuevo"; 
    }

    public String getSerialnumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }

    public int getPuertosEthernet() {
        return puertosEthernet;
    }

    public void setPuertosEthernet(int puertosEthernet) {
        this.puertosEthernet = puertosEthernet;
    }

    public boolean isPuertoCoaxial() {
        return puertoCoaxial;
    }

    public void setPuertoCoaxial(boolean puertoCoaxial) {
        this.puertoCoaxial = puertoCoaxial;
    }

    public String getProtocoloRed() {
        return protocoloRed;
    }

    public void setProtocoloRed(String protocoloRed) {
        this.protocoloRed = protocoloRed;
    }

    public int getNroLEDs() {
        return nroLEDs;
    }

    public void setNroLEDs(int nroLEDs) {
        this.nroLEDs = nroLEDs;
    }

    public boolean isFirewall() {
        return firewall;
    }

    public void setFirewall(boolean firewall) {
        this.firewall = firewall;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public RefaccionHardware getDocRefaccion() {
        return docRefaccion;
    }

    public void setDocRefaccion(RefaccionHardware docRefaccion) {
        this.docRefaccion = docRefaccion;
    }

    public DescargaDrivers getDocDriversl() {
        return docDrivers;
    }

    public void setDocDriversl(DescargaDrivers docDriversl) {
        this.docDrivers = docDriversl;
    }

    public List getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(List solicitudes) {
        this.solicitudes = solicitudes;
    }
    
    public void addSolicitud(SolicitudArreglo s){
        solicitudes.add(s);
    }
    public void MarcarRoto(){
        this.estado = "roto";
    }
    public void MarcarReparado(){
        this.estado = "Reparado";
    }
    public boolean tieneSolicitudPendiente(){
        for(SolicitudArreglo s : solicitudes){
            if(s.getPedidoVisita()== null) 
                return true;
        }
        return false;
    }
    public static void informesSolicitudesPorMarca(List<Modem>modems){
        System.out.println("informe de solicitudes por marca");
        for(Modem m : modems){
            System.out.println("marca:" + m.marca + "Solicitudes" + m.solicitudes.size());
        }
    }
    
    @Override
    public String toString() {
        return "Modem{serial='" + serialNumber + "', marca='" + marca + "', estado='" + estado + "'}";
    }

   
}
