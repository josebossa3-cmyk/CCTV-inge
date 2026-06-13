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
public class DescargaDrivers extends Documento {
    
    private String urlDescarga;
    private String sistemaOperativoCompatible;
    private String checksumMD5;
    
    public DescargaDrivers(String codigoDoc, String titulo,
                           LocalDate fechaEmision, String version, Modem modem,
                           String urlDescarga, String sistemaOperativoCompatible,
                           String checksumMD5) {
        super(codigoDoc, titulo, fechaEmision, version, modem);
        this.urlDescarga                = urlDescarga;
        this.sistemaOperativoCompatible = sistemaOperativoCompatible;
        this.checksumMD5                = checksumMD5;
    }

    public String getUrlDescarga() {
        return urlDescarga;
    }

    public void setUrlDescarga(String urlDescarga) {
        this.urlDescarga = urlDescarga;
    }

    public String getSistemaOperativoCompatible() {
        return sistemaOperativoCompatible;
    }

    public void setSistemaOperativoCompatible(String sistemaOperativoCompatible) {
        this.sistemaOperativoCompatible = sistemaOperativoCompatible;
    }

    public String getChecksumMD5() {
        return checksumMD5;
    }

    public void setChecksumMD5(String checksumMD5) {
        this.checksumMD5 = checksumMD5;
    }
    
    
    @Override
    public void actualizarContenido(String nuevaVersion, LocalDate fecha) {
        setVersion(nuevaVersion);
        setFechaEmision(fecha);
        System.out.println("DescargaDrivers actualizada a versión " + nuevaVersion);
    }
    
}
