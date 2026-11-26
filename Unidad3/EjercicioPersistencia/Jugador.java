public class Jugador {

    private String nombre, alias;
    private int puntos, healthPoints;

    public Jugador(String alias, int healthPoints, String nombre, int puntos) {
        this.alias = alias;
        this.healthPoints = healthPoints;
        this.nombre = nombre;
        this.puntos = puntos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public void setHealthPoints(int healthPoints) {
        this.healthPoints = healthPoints;
    }

     @Override 
    public String toString()
    {
        return "Jugador:" + nombre +
               "| Alias:" + alias + 
               "| puntos" + puntos +
               "| Healthpoints" + healthPoints;
    }

    
}
