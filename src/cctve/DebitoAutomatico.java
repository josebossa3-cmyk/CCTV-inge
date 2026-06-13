/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cctve;

/**
 *
 * @author JoseBossa
 */
public class DebitoAutomatico {
    
    private String banco;
    private String numeroCuenta;
    private String titular;
    private boolean activo;
    private Abonado abonado;

    public DebitoAutomatico(String banco, String numeroCuenta, String titular, Abonado abonado) {
        this.banco = banco;
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.activo = activo;
        this.abonado = abonado;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Abonado getAbonado() {
        return abonado;
    }

    public void setAbonado(Abonado abonado) {
        this.abonado = abonado;
    }
    
    @Override
    public String toString() {
        return "DebitoAutomatico{banco='" + banco + "', cuenta='" + numeroCuenta + "', activo=" + activo + "}";
    }
}
