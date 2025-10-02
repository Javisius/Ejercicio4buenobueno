import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Controladora del combate por turnos.
 * - No imprime en consola: devuelve Strings para que los muestre Main.
 * - Sin while(true) ni break: el bucle principal vive en Main usando condiciones claras.
 */
public class Juego {

    private Combatiente jugador;
    private final List<Combatiente> enemigos = new ArrayList<>();
    private final List<String> registroAcciones = new ArrayList<>(); // mantener últimas 3
    private final Random random = new Random();

    // ====== Setup ======
    /** Inicia una batalla con el jugador y una lista de enemigos. */
    public void iniciar(Combatiente jugador, List<Combatiente> enemigosIniciales) {
        this.jugador = jugador;
        this.enemigos.clear();
        if (enemigosIniciales != null) {
            this.enemigos.addAll(enemigosIniciales);
        }
        registroAcciones.clear();
        if (jugador != null) registrarAccion(jugador.mensajeInicio());
        for (Combatiente e : this.enemigos) {
            registrarAccion(e.mensajeInicio());
        }
    }

    /** Crea 1–3 enemigos al azar con stats simples, habilidades e ítems básicos. */
    public List<Combatiente> generarEnemigosAleatorios() {
        List<Combatiente> lista = new ArrayList<>();
        int cantidad = 1 + random.nextInt(3); // 1..3
        for (int i = 0; i < cantidad; i++) {
            boolean esJefe = random.nextBoolean();
            if (esJefe) {
                Jefe jefe = new Jefe("Jefe-" + (i + 1), 120 + random.nextInt(21), 14 + random.nextInt(5), 6);
                // habilidades e ítems simples
                jefe.agregarHabilidad(new HabilidadAtaque("Golpe Brutal", "Ataque con furia", 6));
                jefe.agregarHabilidad(new HabilidadDefensa("Piel Pétrea", "Endurece la piel", 8));
                jefe.agregarItem(new ItemCuracion("Poción Mayor", "Cura 30", 1, 30));
                lista.add(jefe);
            } else {
                VillanoNormal v = new VillanoNormal("Villano-" + (i + 1), 75 + random.nextInt(26), 10 + random.nextInt(5), "veneno");
                v.agregarHabilidad(new HabilidadAtaque("Puñalada Venenosa", "Inflige daño adicional", 4));
                v.agregarItem(new ItemCuracion("Hierbas", "Cura 15", 1, 15));
                lista.add(v);
            }
        }
        return lista;
    }

    // ====== Estado y utilidades ======
    public Combatiente getJugador() { return jugador; }
    public List<Combatiente> getEnemigos() { return Collections.unmodifiableList(enemigos); }

    /** Últimas 3 acciones (inmutables para mostrar en pantalla). */
    public List<String> getRegistroAcciones() {
        return Collections.unmodifiableList(registroAcciones);
    }

    /** Agrega una acción al registro, manteniendo solo las últimas 3. */
    public void registrarAccion(String msg) {
        if (msg == null || msg.isEmpty()) return;
        registroAcciones.add(msg);
        if (registroAcciones.size() > 3) {
            // elimina la más antigua
            registroAcciones.remove(0);
        }
    }

    /** Resumen del estado actual del jugador y los enemigos. */
    public String getEstado() {
        StringBuilder sb = new StringBuilder();
        if (jugador != null) {
            sb.append("[Jugador] ").append(jugador.getNombre())
              .append("  PV=").append(jugador.getVida())
              .append("  ATK=").append(jugador.getAtaque())
              .append("  It=").append(jugador.getInventario().size())
              .append("  Hab=").append(jugador.getHabilidades().size())
              .append("\n");
        }
        for (int i = 0; i < enemigos.size(); i++) {
            Combatiente e = enemigos.get(i);
            sb.append("[E").append(i).append("] ").append(e.getNombre())
              .append("  PV=").append(e.getVida())
              .append("  ATK=").append(e.getAtaque())
              .append("  It=").append(e.getInventario().size())
              .append("  Hab=").append(e.getHabilidades().size());
            if (!e.estaVivo()) sb.append("  (KO)");
            sb.append("\n");
        }
        return sb.toString();
    }

    /** Lista de enemigos vivos. */
    public List<Combatiente> enemigosVivos() {
        List<Combatiente> vivos = new ArrayList<>();
        for (Combatiente e : enemigos) {
            if (e != null && e.estaVivo()) vivos.add(e);
        }
        return vivos;
    }

    /** ¿Terminó la batalla? (jugador KO o todos los enemigos KO) */
    public boolean batallaTerminada() {
        boolean jugadorFuera = (jugador == null) || !jugador.estaVivo();
        boolean sinEnemigosVivos = enemigosVivos().isEmpty();
        return jugadorFuera || sinEnemigosVivos;
    }

    /** Obtiene un objetivo seguro por índice; devuelve null si no es válido. */
    public Combatiente seleccionarObjetivo(List<Combatiente> lista, int indice) {
        if (lista == null || indice < 0 || indice >= lista.size()) return null;
        Combatiente c = lista.get(indice);
        return (c != null && c.estaVivo()) ? c : null;
    }

    // ====== Turno del jugador (llamadas desde Main) ======
    /** Ataca a un enemigo por índice (ver índices en getEstado()). */
    public String turnoJugadorAtacar(int indiceEnemigo) {
        if (jugador == null || !jugador.estaVivo()) {
            String m = "El jugador no puede atacar.";
            registrarAccion(m);
            return m;
        }
        Combatiente objetivo = seleccionarObjetivo(enemigos, indiceEnemigo);
        String m = (objetivo == null) ? "Objetivo inválido." : jugador.atacar(objetivo);
        registrarAccion(m);
        return m;
    }

    /**
     * Usa ítem del jugador.
     * @param indiceItem índice en el inventario del jugador
     * @param usarEnJugador si true, aplica en el propio jugador; si false, en el enemigo por índice
     * @param indiceEnemigo si usarEnJugador==false, índice del enemigo objetivo
     */
    public String turnoJugadorUsarItem(int indiceItem, boolean usarEnJugador, int indiceEnemigo) {
        if (jugador == null || !jugador.estaVivo()) {
            String m = "El jugador no puede usar ítems.";
            registrarAccion(m);
            return m;
        }
        Combatiente objetivo = usarEnJugador ? jugador : seleccionarObjetivo(enemigos, indiceEnemigo);
        String m = jugador.usarItem(indiceItem, objetivo);
        registrarAccion(m);
        return m;
    }

    /**
     * Usa una habilidad del jugador.
     * @param indiceHabilidad índice en la lista de habilidades del jugador
     * @param indiceEnemigo objetivo enemigo por índice (si la habilidad es defensiva, puedes pasar -1 y se aplicará a sí mismo desde Main)
     */
    public String turnoJugadorUsarHabilidad(int indiceHabilidad, int indiceEnemigo) {
        if (jugador == null || !jugador.estaVivo()) {
            String m = "El jugador no puede usar habilidades.";
            registrarAccion(m);
            return m;
        }
        Combatiente objetivo = (indiceEnemigo < 0) ? jugador : seleccionarObjetivo(enemigos, indiceEnemigo);
        String m = jugador.usarHabilidad(indiceHabilidad, objetivo);
        registrarAccion(m);
        return m;
    }

    /** El jugador decide pasar su turno. */
    public String turnoJugadorPasar() {
        String m = (jugador == null) ? "No hay jugador." : (jugador.getNombre() + " pasó su turno.");
        registrarAccion(m);
        return m;
    }

    // ====== Turnos de los enemigos (automáticos) ======
    /**
     * Ejecuta una "sub-ronda" de enemigos: cada enemigo vivo actúa una vez.
     * Devuelve la lista de mensajes de esta fase y actualiza el registro (últimas 3).
     */
    public List<String> turnoEnemigosAuto() {
        List<String> mensajes = new ArrayList<>();
        for (Combatiente e : enemigos) {
            if (e != null && e.estaVivo() && jugador != null && jugador.estaVivo()) {
                String m;
                if (e instanceof Jefe) {
                    m = ((Jefe) e).elegirAccionAutomatica(enemigos, List.of(jugador));
                } else if (e instanceof VillanoNormal) {
                    m = ((VillanoNormal) e).elegirAccionAutomatica(enemigos, List.of(jugador));
                } else {
                    // fallback simple: ataca al jugador
                    m = e.atacar(jugador);
                }
                mensajes.add(m);
                registrarAccion(m);
            }
        }
        return mensajes;
    }
}

