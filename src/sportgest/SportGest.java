/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sportgest;

/**
 *
 * @author usumaniana
 */
public class SportGest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Instalacion padel = new Instalacion("Pádel", TipoInstalacion.PADEL, 5.0);
        
        Instalacion padel2 = new Instalacion(padel);
        
        Instalacion tenis = new Instalacion("Tenis", TipoInstalacion.TENIS, 4.5);
        Instalacion futbol = new Instalacion("Fútbol", TipoInstalacion.FUTBOL, 6.75);

        System.out.println(padel2);
        
        
        
    }

}
