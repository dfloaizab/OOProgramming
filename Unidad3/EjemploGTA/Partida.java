
import java.util.ArrayList;

public class Partida {

    //Dependencia de la clase Sesion:
    Sesion sesionPartida;

    private String nombreJugador;
    //Relación de dependencia con fecha:
    private Fecha fechaInicio, fechaFin;

    //Relaciones con las demás clases:
    private ArrayList<Personaje> personajes;

    public Partida(Fecha fechaFin, Fecha fechaInicio, String nombreJugador, ArrayList<Personaje> personajes, Sesion sesionPartida) {
        this.fechaFin = fechaFin;
        this.fechaInicio = fechaInicio;
        this.nombreJugador = nombreJugador;
        this.personajes = personajes;
        this.sesionPartida = sesionPartida;
    }


    public void agregarPersonaje(Personaje nuevoPersonaje)
    {
        //Agregar nuevo personaje a la colección de personajes:
    }


    
}
