import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Creamos la lista donde estarán los robots
        ArrayList<Robot> arena = new ArrayList<>();

        // Preguntamos cuántos robots participarán
        System.out.print("Cuantos robots van a participar: "); 
        Integer cantidad = scanner.nextInt();

        // Creamos los robots
        for(int i = 0; i < cantidad; i++){

            scanner.nextLine();

            System.out.println("Robot " + (i + 1));

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Energia: ");
            Integer energia = scanner.nextInt();

            System.out.print("Ataque: ");
            Integer ataque = scanner.nextInt();

            // Creamos el objeto
            Robot robot = new Robot(nombre, energia, ataque);

            // Agregamos el objeto al ArrayList
            arena.add(robot);
        }

        Integer turno = 1;

        // El torneo continúa mientras exista más de un robot
        while(arena.size() > 1){

            System.out.println("\n===== Turno " + turno + " =====");

            // Mostramos todos los robots disponibles
            for(int i = 0; i < arena.size(); i++){

                System.out.print(i + ". ");
                arena.get(i).mostrarEstado();
            }

            // Elegimos el robot que realizará la acción
            System.out.print("Numero del robot que juega: ");
            int posicion = scanner.nextInt();

            // Obtenemos el robot seleccionado
            Robot jugador = arena.get(posicion);

            // Menú de opciones
            System.out.println("1. Atacar");
            System.out.println("2. Reparar");

            System.out.print("Opcion: ");
            Integer opcion = scanner.nextInt();

            if(opcion == 1){

                System.out.print("Numero del robot a atacar: ");
                int objetivo = scanner.nextInt();

                // Obtenemos el robot enemigo
                Robot enemigo = arena.get(objetivo);

                // Llamamos al método atacar
                jugador.atacar(enemigo);

                // Comprobamos si el enemigo fue derrotado
                if(enemigo.energia <= 0){

                    System.out.println(enemigo.nombre
                            + " quedo fuera de combate");

                    // Eliminamos al enemigo del ArrayList
                    arena.remove(enemigo);
                }

            }else if(opcion == 2){

                // El jugador se repara a sí mismo
                jugador.reparar();

            }else{

                System.out.println("Opcion incorrecta");
            }

            turno++;
        }

        // Mostramos al ganador
        if(arena.size() == 1){

            System.out.println("\n====================");
            System.out.println("Ganador: " + arena.get(0).nombre);
            System.out.println("====================");
        }

        scanner.close();
    }
}