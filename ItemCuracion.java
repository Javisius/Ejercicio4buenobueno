/**
 * Ítem de curación: restaura puntos de vida al objetivo.
 * No imprime en consola; devuelve un mensaje para que lo muestre Main.
 */
public class ItemCuracion extends Item {

    private int puntosCurados;

    public ItemCuracion(String nombre, String descripcion, int cantidad, int puntosCurados) {
        super(nombre, descripcion, cantidad);
        this.puntosCurados = Math.max(0, puntosCurados);
    }

    public int getPuntosCurados() {
        return puntosCurados;
    }

    public void setPuntosCurados(int valor) {
        this.puntosCurados = Math.max(0, valor);
    }

    @Override
    public String usar(Combatiente usuario, Combatiente objetivo) {
        if (!tieneUsos()) return "El ítem no tiene usos.";
        if (usuario == null) return "No hay un usuario válido para el ítem.";

        // Si no se pasa objetivo, se cura a sí mismo
        Combatiente beneficiado = (objetivo != null) ? objetivo : usuario;

        if (!consumir()) return "El ítem no tiene usos.";

        beneficiado.curar(puntosCurados);
        return usuario.getNombre() + " usó " + getNombre() +
               " en " + beneficiado.getNombre() +
               " y curó " + puntosCurados + " de vida. Vida actual: " + beneficiado.getVida() + ".";
    }
}
