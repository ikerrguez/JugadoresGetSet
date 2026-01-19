public class Principal {
        public static void main(String[] args) {


            //3º Instancia 3 objetos e intenta dar valor a sus propiedades
            Jugador jugador1 = new Jugador();
            Jugador jugador2 = new Jugador();
            Jugador jugador3 = new Jugador();

            //4º ¿Puedes darles valor? => Si puedes, algo has hecho mal, ¿se te olvidó encapsular las propiedades? => HAZLO!
            jugador1.setNombre("Vini Jr");
            jugador1.setEquipo("Real Madrid");
            jugador1.setEdad(25);
            System.out.println("El nombre del jugador 1 es " + jugador1.getNombre());
            System.out.println("El equipo del jugador 1 es el " + jugador1.getEquipo());
            System.out.println("La edad del jugador 1 es " + jugador1.getEdad());

            jugador2.setNombre("Yeremay Hernández");
            jugador2.setEquipo("Real Club Deportivo de la Coruña");
            jugador2.setEdad(23);
            System.out.println("");
            System.out.println("El nombre del jugador 2 es " +jugador2.getNombre());
            System.out.println("El equipo del jugador 2 es el " +jugador2.getEquipo());
            System.out.println("La edad del jugador 2 es " +jugador2.getEdad());

            jugador3.setNombre("Lucas Paquetá");
            jugador3.setEquipo("West Ham");
            jugador3.setEdad(28);
            System.out.println("");
            System.out.println("El nombre del jugador 3 es " +jugador3.getNombre());
            System.out.println("El equipo del jugador 3 es el " +jugador3.getEquipo());
            System.out.println("La edad del jugador 3 es " +jugador3.getEdad());

            //5º ¿Puedes darles valor ahora? no, no puedes, claro que no => corre a hacer getters y setter para cada propiedad!
        /*
        get=> devuelve el valor de la propiedad, por lo tanto:
                tiene que ser público, devuelve el mismo tipo de dato que la propiedad, se llama getPropiedad y no usa parámetros

        set=> cambia el valor de la propiedad: por lo tanto:
                tiene que ser público, normalmente es void porque solo interesa cambiar el valor de la propiedad, se llama
                setPropiedad y como parámetro deberá recibir el mismo tipo de dato que tiene la propiedad
         */

            //7º Imprime los valores de los 3 jugadores

            //8º Cambia valores en alguno o en todos los jugadores

            //9º Vuelve a imprimir los valores de los jugadores

            //13º Imprime por consola cuántos jugadores se han instanciado, ¿puedes hacerlo sin usar un get? => MAL, corre
            //a encapsular la propiedad contador y hazle un getter (NO LE HAGAS SETTER).
            System.out.println("");
            System.out.println("Se han instanciado " + Jugador.getContador() + " jugadores");

        }
    }
