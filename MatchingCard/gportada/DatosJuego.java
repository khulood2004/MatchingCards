/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gportada;

/**
 *
 * @author User
 */
public class DatosJuego {
    private static DatosJuego instancia;
    private String nombreJugador;

    private DatosJuego() { }

    public static DatosJuego getInstance() {
        if (instancia == null) {
            instancia = new DatosJuego();
        }
        return instancia;
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public void setNombreJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
    }
}
