
package cctve;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JoseBossa
 */
public class Cctve {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   
    Modem modem = new Modem("SN-001", "Cisco", 150.0, 4, true, "TCP/IP", 6, true);
    Domicilio dom = new Domicilio("Rivadavia", "San Martín", 450, "Centro");
    Abonado abonado = new Abonado("Juan Perez", "2664-111222", "juan@mail.com", dom, "telefono");

  
    LiderCuadrilla lider = new LiderCuadrilla(1, "Roberto Diaz", "2664-999888", 8);
    Trabajador aux1 = new Trabajador(10, "Carlos Ruiz", "Técnico");
    Trabajador aux2 = new Trabajador(11, "Luis Torres", "Técnico");
    
   
    Cuadrilla cuadrilla = new Cuadrilla(1, "Camioneta 1", "Herramientas", lider, aux1, aux2);
    
    List<Abonado> abonados = new ArrayList<>();
    List<Modem> modems = new ArrayList<>();
    List<SolicitudArreglo> solicitudes = new ArrayList<>();
    List<Cuadrilla> cuadrillas = new ArrayList<>();

    abonados.add(abonado);
    modems.add(modem);
    cuadrillas.add(cuadrilla);

    
    DepartamentoProblemasTecnicos dpt = new DepartamentoProblemasTecnicos("DPT CCTVe", "Ing. Gomez", "2664-700700", abonados, modems, solicitudes, cuadrillas);
    System.out.println("Procesando Denuncia");
    SolicitudArreglo sol1 = dpt.recibirDenuncia(abonado, modem, "Sin señal tras tormenta", 2, "SOL-001");

    System.out.println("\nProbando Control de Duplicados ");
    dpt.recibirDenuncia(abonado, modem, "Sigue sin señal", 2, "SOL-002");

    System.out.println("\nAsignacion de Visita Tecnica ");
    VisitaTecnica visita1 = dpt.generarVisitaTecnica(sol1, 1, "Rivadavia 450", "Pequeña");

    System.out.println("\nCierre de Reparacion");
    lider.informarReparacionCompletada(visita1, "\nSe solucionó el problema físico.", LocalDate.now());
   
    System.out.println("-Informes Finales- ");
    dpt.informesSolicitudesPorMarca();
}
}
