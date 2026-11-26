import java.util.ArrayList;

public class Juego {

    private String nombre;
    private ArrayList<Jugador> jugadores;

    public Juego(String nombre) {
        this.nombre = nombre;
        this.jugadores = new ArrayList<>();
    }

    public void agregarJugador(Jugador nuevoJugador)
    {
        jugadores.add(nuevoJugador);
    }
    
    //Método para guardar los jugadores existentes en un archivo plano:
    public void guardarJugadores()
    {

    }

    //método para cargar información de jugadores desde un archivo plano:
    public void cargarJugadores(String rutaArchivo)
    {
        
    }


}
