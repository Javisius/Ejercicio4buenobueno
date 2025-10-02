import java.util.List;

/**
 * Enemigo tipo Jefe: más fuerte y con modo "furia".
 * - Atributo propio: furia (potencia habilidades cuando la vida es baja).
 * - No imprime en consola; devuelve mensajes para el registro.
 */
public class Jefe extends Combatiente {

    private int furia;

    // Umbral simple para entrar en "furia" (puedes ajustarlo en Juego si quieres)
    private static final int UMBRAL_FURIA = 30;

    public Jefe(String nombre, int vida, int ataque, int furia) {
        super(nombre, vida, ataque);
        this.furia = Math.max(0, furia);
    }

    // --- Getters / Setters ---
    public int getFuria() { return furia; }

    public void setFuria(int valor) { this.furia = Math.max(0, valor); }

    /** ¿El jefe está en estado de furia? (vida baja según umbral fijo) */
    public boolean estaEnFuria() {
        return getVida() <= UMBRAL_FURIA;
    }

    /**
     * Usa la primera habilidad potenciada por la furia (si hay).
     * Si la habilidad es de ataque, aumenta temporalmente el ataque del jefe.
     */
    public String usarHabilidadEnfurecida(Combatiente objetivo) {
        if (!estaVivo()) return getNombre() + " no puede usar habilidades; está fuera de combate.";
        if (objetivo == null || !objetivo.estaVivo()) return "No hay un objetivo válido.";
        if (getHabilidades().isEmpty()) return getNombre() + " no tiene habilidades.";

        // Usamos la primera habilidad
        HabilidadEspecial hab = getHabilidades().get(0);

        // Potenciamos solo si tiene sentido (ataque): subimos ataque temporalmente
        String mensaje;
        int original = getAtaque();
        setAtaque(original + furia);
        mensaje = hab.aplicar(this, objetivo) + " (potenciado por furia +" + furia + ")";
        // restauramos
        setAtaque(original);
        return mensaje;
    }

    /**
     * Lógica sencilla para tomar una acción automática en su turno:
     * 1) Si está en furia y tiene habilidad, usa habilidad potenciada.
     * 2) Si tiene ítems, intenta usar el primero sobre sí mismo o el objetivo.
     * 3) Si no, ataca al primer enemigo vivo.
     */
    public String elegirAccionAutomatica(List<Combatiente> aliados, List<Combatiente> enemigos) {
        if (!estaVivo()) return getNombre() + " no puede actuar; está fuera de combate.";

        Combatiente objetivo = primerVivo(enemigos);
        if (objetivo == null) return getNombre() + " no tiene a quién atacar.";

        // 1) Habilidad potenciada si está en furia
        if (estaEnFuria() && !getHabilidades().isEmpty()) {
            return usarHabilidadEnfurecida(objetivo);
        }

        // 2) Usar un ítem simple si hay alguno (curación si está bajo de vida, si no, ataque)
        if (!getInventario().isEmpty()) {
            // prioridad: curarse a sí mismo si está bajo de vida
            int idx = 0; // tomamos el primero por simplicidad
            return usarItem(idx, (getVida() <= UMBRAL_FURIA) ? this : objetivo);
        }

        // 3) Ataque básico
        return atacar(objetivo);
    }

    /** Devuelve el primer combatiente vivo en la lista o null si no hay. */
    private Combatiente primerVivo(List<Combatiente> lista) {
        if (lista == null) return null;
        for (Combatiente c : lista) {
            if (c != null && c.estaVivo()) return c;
        }
        return null;
    }

    @Override
    public String mensajeInicio() {
        return getNombre() + ": ¡Me inclinarán... o caerán!";
    }

    @Override
    public String toString() {
        return "Jefe{nombre='" + getNombre() + "', vida=" + getVida() +
               ", ataque=" + getAtaque() + ", furia=" + furia + "}";
    }
}
