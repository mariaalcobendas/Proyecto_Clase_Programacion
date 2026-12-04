/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest;

/**
 *
 * @author usumaniana
 */
public class Instalacion {

    public static final double IVA = 0.21;

    public static int numeroInstalaciones = 0;

    private String nombreInstalacion;
    private double precioPorHora;
    private TipoInstalacion tipo;
    private boolean disponibilidad;

    public Instalacion(Instalacion original) {
        this.nombreInstalacion = original.nombreInstalacion;
        this.precioPorHora = original.precioPorHora;
        this.tipo = original.tipo;
        this.disponibilidad = original.disponibilidad;
    }

    public Instalacion(String nombreInstalacion, TipoInstalacion tipo, double precioPorHora) {
        this.nombreInstalacion = nombreInstalacion;
        this.tipo = tipo;
        this.precioPorHora = precioPorHora;
        this.disponibilidad = true;
        numeroInstalaciones++;
    }

    public String mostrarInformacion() {
        return "Nombre de la instalacion:\t" + nombreInstalacion
                + "\nTipo de instalacion:\t\t" + tipo
                + "\nPrecio Por Hora:\t\t" + precioPorHora
                + "\nDisponibilidad:\t\t\t" + disponibilidad;
    }

    public double calcularPrecio(int horas) {
        return precioPorHora * horas;
    }

    public boolean cambiarDisponibilidad(boolean disponible) {
        return disponibilidad = disponible;
    }

    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

    public String getNombreInstalacion() {
        return nombreInstalacion;
    }

    public void setNombreInstalacion(String nombreInstalacion) {
        this.nombreInstalacion = nombreInstalacion;
    }

    public TipoInstalacion getTipoInstalacion() {
        return tipo;
    }

    public double getPrecioPorHora() {
        return precioPorHora;
    }

    public double setPrecioPorHora(double precioPorHora) {
        if (precioPorHora >= 0){
            this.precioPorHora = precioPorHora;
        } else {
            System.out.println("No puedes poner precios negativos.");
        }
        return this.precioPorHora;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
    
    @Override
    public String toString() {
        return "Nombre de la instalacion:\t" + nombreInstalacion
                + "\nTipo de instalacion:\t\t" + tipo
                + "\nPrecio Por Hora:\t\t" + precioPorHora
                + "\nDisponibilidad:\t\t\t" + disponibilidad;

    }
}