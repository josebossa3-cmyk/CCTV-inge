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
public class LiderCuadrilla extends Trabajador {

    private String nroContactoEmergencia;
    private int aniosExperiencia;

    private Cuadrilla cuadrillaLiderada;

    public LiderCuadrilla(int id, String nombre,String nroContactoEmergencia, int aniosExperiencia) {
        super(id, nombre, "Lider de Cuadrilla");
        this.nroContactoEmergencia = nroContactoEmergencia;
        this.aniosExperiencia= aniosExperiencia;
        this.cuadrillaLiderada= null;
    }

    public LiderCuadrilla(String nroContactoEmergencia, int aniosExperiencia, Cuadrilla cuadrillaLiderada, int id, String nombre, String puesto) {
        super(id, nombre, puesto);
        this.nroContactoEmergencia = nroContactoEmergencia;
        this.aniosExperiencia = aniosExperiencia;
        this.cuadrillaLiderada = cuadrillaLiderada;
    }

   

    public void recibirRecordatorios(List<SolicitudArreglo> solicitudes, List<VisitaTecnica> visitas) {
        System.out.println("recordatorio diario para " + getNombre());
        System.out.println("Solicitudes: " + solicitudes.size());
        for (SolicitudArreglo s : solicitudes) System.out.println("  " + s);
        System.out.println("Visitas: " + visitas.size());
        for (VisitaTecnica v : visitas) System.out.println("  " + v);
    }

    public void informarReparacionCompletada(VisitaTecnica visita, String observaciones, LocalDate fechaEfectiva) {
    if (visita == null) {
        System.out.println("No se puede reportar la reparacion porque la visita es invalida.");
        return; 
    }

    visita.setFechaReparacion(fechaEfectiva);
    visita.setObservaciones(observaciones);
    if (visita.getSolicitudArreglo() != null && visita.getSolicitudArreglo().getModem() != null) {
        visita.getSolicitudArreglo().getModem().MarcarReparado();
    }
    if (cuadrillaLiderada != null) {
        cuadrillaLiderada.liberar();
    }
    System.out.println("Reparacion completada. Visita " + visita.getNroVisita() + " cerrada.");
}

    public void consultarDatosModem(Modem modem) {
        System.out.println("Consultando:" + modem);
        System.out.println("Refaccion: " + modem.getDocRefaccion());
        System.out.println("Drivers:   " + modem.getDocDriversl());
    }

    @Override
    public String toString() {
        return "LiderCuadrilla{id=" + getId() + ", nombre='" + getNombre() +
               "', exp=" + aniosExperiencia + " anios}";
    }
}
    

