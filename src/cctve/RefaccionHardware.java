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
public class RefaccionHardware extends Documento {

    private String listaComponentes;
    private String procedimientoReparacion;
    private String herramientasNecesarias;

    public RefaccionHardware(String codigoDoc, String titulo,
                             LocalDate fechaEmision, String version, Modem modem,
                             String listaComponentes, String procedimientoReparacion,
                             String herramientasNecesarias) {
        super(codigoDoc, titulo, fechaEmision, version, modem);
        this.listaComponentes        = listaComponentes;
        this.procedimientoReparacion = procedimientoReparacion;
        this.herramientasNecesarias  = herramientasNecesarias;
    }

    public String getListaComponentes() {
        return listaComponentes;
    }

    public void setListaComponentes(String listaComponentes) {
        this.listaComponentes = listaComponentes;
    }

    public String getProcedimientoReparacion() {
        return procedimientoReparacion;
    }

    public void setProcedimientoReparacion(String procedimientoReparacion) {
        this.procedimientoReparacion = procedimientoReparacion;
    }

    public String getHerramientasNecesarias() {
        return herramientasNecesarias;
    }

    public void setHerramientasNecesarias(String herramientasNecesarias) {
        this.herramientasNecesarias = herramientasNecesarias;
    }

    
    
    @Override
    public void actualizarContenido(String nuevaVersion, LocalDate fecha) {
        setVersion(nuevaVersion);
        setFechaEmision(fecha);
        System.out.println("RefaccionHardware actualizada a versión " + nuevaVersion);
    }
}
