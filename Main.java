import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== JUEGO DE BATALLA (POO) ===");

        // 1) Elegir rol del jugador
        System.out.println("Elige tu rol:");
        System.out.println("1) Guerrero (mucha vida/ataque, pocos ítems)");
        System.out.println("2) Explorador (vida/ataque normal, muchos ítems)");
        int opcionRol = leerEntero("Opción (1-2): ", 1, 2);

        Combatiente jugador = crearJugador(opcionRol);

        // 2) Crear juego y enemigos
        Juego juego = new Juego();
        List<Combatiente> enemigos = juego.generarEnemigosAleatorios();
        juego.iniciar(jugador, enemigos);

        boolean seguir = true;

        // 3) Bucle principal (sin while(true), sin break)
        while (seguir && !juego.batallaTerminada()) {
            // Mostrar estado y últimas acciones
            limpiarPantalla();
            System.out.println("----- ESTADO -----");
            System.out.print(juego.getEstado());
            System.out.println("------------------");
            System.out.println("Últimas acciones:");
            for (String a : juego.getRegistroAcciones()) {
                System.out.println("• " + a);
            }
            System.out.println("------------------");

            // Menú del turno del jugador
            System.out.println("Tu turno. Elige acción:");
            System.out.println("1) Atacar");
            System.out.println("2) Usar ítem");
            System.out.println("3) Usar habilidad");
            System.out.println("4) Pasar turno");
            System.out.println("5) Salir de la batalla");
            int opcion = leerEntero("Opción (1-5): ", 1, 5);

            if (opcion == 1) {
                // Atacar
                listarEnemigos(juego.getEnemigos());
                int idx = leerEntero("Atacar a enemigo [índice]: ", 0, juego.getEnemigos().size() - 1);
                String msg = juego.turnoJugadorAtacar(idx);
                System.out.println(msg);
                pausar();

            } else if (opcion == 2) {
                // Usar ítem
                if (jugador.getInventario().isEmpty()) {
                    System.out.println("No tienes ítems.");
                    pausar();
                } else {
                    listarItems(jugador);
                    int idxItem = leerEntero("Ítem [índice]: ", 0, jugador.getInventario().size() - 1);
                    System.out.println("¿En quién usar?");
                    System.out.println("1) En mí");
                    System.out.println("2) En enemigo");
                    int t = leerEntero("Opción (1-2): ", 1, 2);
                    boolean enMi = (t == 1);
                    int idxEnemigo = -1;
                    if (!enMi) {
                        listarEnemigos(juego.getEnemigos());
                        idxEnemigo = leerEntero("Enemigo [índice]: ", 0, juego.getEnemigos().size() - 1);
                    }
                    String msg = juego.turnoJugadorUsarItem(idxItem, enMi, idxEnemigo);
                    System.out.println(msg);
                    pausar();
                }

            } else if (opcion == 3) {
                // Usar habilidad
                if (jugador.getHabilidades().isEmpty()) {
                    System.out.println("No tienes habilidades.");
                    pausar();
                } else {
                    listarHabilidades(jugador);
                    int idxHab = leerEntero("Habilidad [índice]: ", 0, jugador.getHabilidades().size() - 1);
                    System.out.println("¿Objetivo?");
                    System.out.println("1) Yo mismo");
                    System.out.println("2) Enemigo");
                    int t = leerEntero("Opción (1-2): ", 1, 2);
                    int idxEnemigo = -1;
                    if (t == 2) {
                        listarEnemigos(juego.getEnemigos());
                        idxEnemigo = leerEntero("Enemigo [índice]: ", 0, juego.getEnemigos().size() - 1);
                    }
                    String msg = juego.turnoJugadorUsarHabilidad(idxHab, idxEnemigo);
                    System.out.println(msg);
                    pausar();
                }

            } else if (opcion == 4) {
                // Pasar
                String msg = juego.turnoJugadorPasar();
                System.out.println(msg);
                pausar();

            } else {
                // Salir 
                seguir = false;
                System.out.println("Has elegido salir de la batalla.");
                pausar();
            }

            // Turno de enemigos (solo si no terminó y el jugador no salió)
            if (seguir && !juego.batallaTerminada()) {
                List<String> ms = juego.turnoEnemigosAuto();
                limpiarPantalla();
                System.out.println("Turno de los enemigos...");
                for (String m : ms) System.out.println("• " + m);
                pausar();
            }
        }

        // 4) Resultado final
        limpiarPantalla();
        System.out.println("===== RESULTADO =====");
        if (!seguir) {
            System.out.println("Saliste de la batalla.");
        } else if (juego.getJugador() != null && juego.getJugador().estaVivo()) {
            System.out.println("¡Victoria! " + juego.getJugador().mensajeFinal());
        } else {
            System.out.println("Derrota... ");
            // Si quieres, podrías mostrar mensajes finales de enemigos aquí.
        }
        System.out.println("=====================");
    }

    // --------- Helpers de UI (solo en Main) ---------

    private static Combatiente crearJugador(int opcionRol) {
        if (opcionRol == 1) {
            Guerrero
