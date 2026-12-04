
import java.util.ArrayList;
import java.util.Scanner;

public class ArenaRobot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Robot> arena = new ArrayList<>();
        ArrayList<Robot> chatarra = new ArrayList<>();

        int turnos = 0;

        System.out.print("Cuantos robots van a participar: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        while (cantidad < 2) {
            System.out.println("Deben participar minimo 2 robots.");
            System.out.print("Cuantos robots van a participar: ");
            cantidad = sc.nextInt();
            sc.nextLine();
        }

        for (int i = 0; i < cantidad; i++) {

            System.out.println("\nRobot " + (i + 1));

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Energia: ");
            Integer energia = sc.nextInt();

            System.out.print("Ataque: ");
            Integer ataque = sc.nextInt();
            sc.nextLine();

            Robot nuevo = new Robot(nombre, energia, ataque);

            arena.add(nuevo);
        }

        while (arena.size() > 1) {

            turnos++;

            System.out.println("\n===== Turno " + turnos + " =====");

            for (int i = 0; i < arena.size(); i++) {
                System.out.print(i + ". ");
                arena.get(i).mostrarEstado();
            }

            System.out.print("Numero del robot que juega: ");
            int posicionJugador = sc.nextInt();

            while (posicionJugador < 0 ||
                    posicionJugador >= arena.size()) {

                System.out.println("Numero no valido.");
                System.out.print("Numero del robot que juega: ");
                posicionJugador = sc.nextInt();
            }

            Robot jugador = arena.get(posicionJugador);

            System.out.println("\n1. Atacar");
            System.out.println("2. Reparar");
            System.out.print("Opcion: ");

            int opcion = sc.nextInt();

            if (opcion == 1) {

                System.out.print("Numero del robot a atacar: ");
                int posicionObjetivo = sc.nextInt();

                while (posicionObjetivo < 0 ||
                        posicionObjetivo >= arena.size()) {

                    System.out.println("Numero no valido.");
                    System.out.print("Numero del robot a atacar: ");
                    posicionObjetivo = sc.nextInt();
                }

                if (posicionJugador == posicionObjetivo) {

                    System.out.println("Un robot no puede atacarse a si mismo.");

                } else {

                    Robot objetivo = arena.get(posicionObjetivo);

                    jugador.atacar(objetivo);

                    if (!objetivo.estaActivo()) {

                        System.out.println(objetivo.nombre
                                + " quedo fuera de combate.");

                        chatarra.add(objetivo);
                        arena.remove(objetivo);
                    }
                }

            } else if (opcion == 2) {

                jugador.reparar();

            } else {

                System.out.println("Opcion no valida.");
            }
        }

        System.out.println("\n===== FIN DEL TORNEO =====");

        System.out.println("Ganador: " + arena.get(0).nombre);

        System.out.println("\n===== ROBOTS ELIMINADOS =====");

        if (chatarra.isEmpty()) {

            System.out.println("No hubo robots eliminados.");

        } else {

            for (int i = 0; i < chatarra.size(); i++) {

                System.out.print((i + 1) + ". ");
                chatarra.get(i).mostrarEstado();
            }
        }

        System.out.println("\nEl torneo duro " + turnos + " turnos.");

        sc.close();
    }
}
