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
public class Cuadrilla {
    private int nroCuadrilla;
    private int cantidadTrabajadores;
    private String equipamiento;
    private String materiales;
     private LiderCuadrilla lider;
    private List<Trabajador> auxiliares;
    private List<VisitaTecnica> visitas;

   public Cuadrilla(int nroCuadrilla, String equipamiento, String materiales, LiderCuadrilla lider, Trabajador aux1, Trabajador aux2) {
    this.nroCuadrilla = nroCuadrilla;
    this.equipamiento = equipamiento;
    this.materiales = materiales;
    this.cantidadTrabajadores = 3;
    this.lider = lider;
    this.auxiliares = new ArrayList<>();
    this.auxiliares.add(aux1);
    this.auxiliares.add(aux2);
    
    this.visitas = new ArrayList<>();
}
    

     public int getNroCuadrilla() {
        return nroCuadrilla;
    }

    public void setNroCuadrilla(int nroCuadrilla) {
        this.nroCuadrilla = nroCuadrilla;
    }

    public int getCantidadTrabajadores() {
        return cantidadTrabajadores;
    }

    public void setCantidadTrabajadores(int cantidadTrabajadores) {
        this.cantidadTrabajadores = cantidadTrabajadores;
    }

    public String getEquipamiento() {
        return equipamiento;
    }

    public void setEquipamiento(String equipamiento) {
        this.equipamiento = equipamiento;
    }

    public String getMateriales() {
        return materiales;
    }

    public void setMateriales(String materiales) {
        this.materiales = materiales;
    }

    public LiderCuadrilla getLider() {
        return lider;
    }

    public void setLider(LiderCuadrilla lider) {
        this.lider = lider;
    }

    public List<Trabajador> getAuxiliares() {
        return auxiliares;
    }

    public void setAuxiliares(List<Trabajador> auxiliares) {
        this.auxiliares = auxiliares;
    }

    public List<VisitaTecnica> getVisitas() {
        return visitas;
    }

    public void setVisitas(List<VisitaTecnica> visitas) {
        this.visitas = visitas;
    }
    
    
    public void liberar() {
        lider.liberar();
        for (Trabajador t : auxiliares) t.liberar();
        System.out.println("Cuadrilla " + nroCuadrilla + " liberada.");
    }

    public static void informeCuadrillasOciosas(List<Cuadrilla> cuadrillas) {
        System.out.println("-Cuadrillas Ociosas-");
        for (Cuadrilla c : cuadrillas) {
            boolean ociosa = true;
            for (VisitaTecnica v : c.visitas) {
                if (v.getFechaReparacion() == null) { ociosa = false; break; }
            }
            if (ociosa) System.out.println(c);
        }
    }

    public static void visitasPorCuadrilla(List<Cuadrilla> cuadrillas) {
        System.out.println("-visitas por Cuadrilla-");
        for (Cuadrilla c : cuadrillas) {
            System.out.println("Cuadrilla " + c.nroCuadrilla + " Visitas: " + c.visitas.size());
        }
    }

    public static void trabajadoresPorCuadrilla(List<Cuadrilla> cuadrillas) {
        System.out.println("-Trabajadores por Cuadrilla-");
        for (Cuadrilla c : cuadrillas) {
            System.out.println("Cuadrilla " + c.nroCuadrilla);
            System.out.println("  Líder: " + c.lider);
            for (Trabajador t : c.auxiliares) System.out.println("  Aux: " + t);
        }
    }

    @Override
    public String toString() {
        return "Cuadrilla{nro:" + nroCuadrilla + ", lider : '" +
               lider.getNombre() + "', trabajadores :" + cantidadTrabajadores + "}";
    }
    
}
