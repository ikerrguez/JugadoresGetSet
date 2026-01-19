public class Jugador {
    //PROPIEDADES DE CLASE E INSTANCIA

    //10º Crea una variable contador de tipo static
    private static int contador = 0;

    //1º Crea 5 propiedades de jugador del tipo que quieras.
    private String nombre;
    private String equipo;
    private int edad;

    //CONSTRUCTORES

    //2º Crea 1 constructor vacío para instanciar objetos.
    public Jugador() {
        contador++;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public String getNombre() { //para ver el nombre de los jugadores
        return this.nombre;
    }

    public String getEquipo() {
        return this.equipo;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    //12º Haz que cada vez que construyamos un objeto el contador aumente en 1

    //GETTER  Y SETTER

    //6º Crea get y set por cada propiedad

    //11º Crea get y set para el contador
    public static int getContador() {
        return contador;
    }
    public static void setContador(int contador) {
        Jugador.contador = contador;

    }
}
