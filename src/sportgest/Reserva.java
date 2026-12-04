/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author usumaniana
 */
public class Reserva {
    
    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;
    
    public Reserva(String codigo, String nombreCliente, Instalacion instalacion,
                LocalDate fecha, LocalTime horaInicio, int duracion){
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }
    
    public double calcularPrecio(double horas){
        double precio = duracion * horas;
        return precio;
    }
    
    public String mostrarInformacion(){
        return "Código:\t" + codigo +
                "Nombre Cliente:\t" + nombreCliente +
                "Instalacion:\t" + instalacion +
                "Fecha:\t" + fecha +
                "Hora Inicio:\t" + horaInicio +
                "Duración:\t" + duracion;
    }
    
}
