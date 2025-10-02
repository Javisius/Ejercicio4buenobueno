import java.util.List;

/**
 * Enemigo básico con una afinidad temática (veneno, fuego, etc.).
 * Lógica de turno sencilla: intenta usar habilidad si tiene; si no, ataca.
 * Puede usar ítems si su vida está baja.
 * No imprime; devuelve mensajes para que los muestre Main.
 */
public class VillanoNormal extends Combatiente {

    private String afinidad;

    public VillanoNormal(String nombre, int vida, int ataque, String afinidad) {
        super(nombre, vida, ataque);
        this.afinidad = (afinidad == null) ? "" : afinidad;
    }

    // --- Getters / Setters ---
    public String getAfinidad() { return afinidad; }
    public void setAfinidad(String afinidad) {
        this.afinidad = (afinidad == null) ? "" : afinidad;
    }

    /**
     * Decide una acción automática muy simple:
     * 1) Si vida baja y tiene ítems, usa el primero (en sí mismo).
     * 2) Si tiene habilidades, usa la primera sobre el primer enemigo vivo.
     * 3) Si no, ataca al primer enemigo vivo.
     */
    public String elegirAccionAutomatica(List<Combatiente> aliados, List<Combatiente> enemigos) {
        if (!estaVivo()) return getNombre() + " no puede actuar; está fuera de combate.";

        Combatiente objetivo = primerVivo(enemigos);
        if (objetivo == null) return getNombre() + " no tiene a quién atacar.";

        // 1) Vida baja → prioriza ítem (si hay)
        final int UMBRAL_CURARSE = 25;
        if (getVida() <= UMBRAL_CURARSE && !getInventario().isEmpty()) {
            return usarItem(0, this); // usa el primer ítem sobre sí mismo
        }

        // 2) Si tiene habilidades, usa la primera
        if (!getHabilidades().isEmpty()) {
            return usarHabilidad(0, objetivo);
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
        return getNombre() + " (" + afinidad + "): ¡No saldrás con vida!";
    }

    @Override
    public String toString() {
        return "VillanoNormal{nombre='" + getNombre() + "', vida=" + getVida() +
               ", ataque=" + getAtaque() + ", afinidad='" + afinidad + "'}";
    }
}
