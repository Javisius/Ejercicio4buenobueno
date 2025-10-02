/**
 * Habilidad defensiva: otorga curación sencilla (efecto defensivo básico).
 * No imprime en consola; devuelve un mensaje para que lo muestre Main.
 */
public class HabilidadDefensa extends HabilidadEspecial {

    private int reduccion; // lo usamos como "puntos de curación" para mantenerlo simple

    public HabilidadDefensa(String nombre, String descripcion, int reduccion) {
        super(nombre, descripcion);
        this.reduccion = Math.max(0, reduccion);
    }

    public int getReduccion() { return reduccion; }

    public void setReduccion(int valor) {
        this.reduccion = Math.max(0, valor);
    }

    @Override
    public String aplicar(Combatiente usuario, Combatiente objetivo) {
        if (usuario == null || !usuario.estaVivo()) {
            return "La habilidad no puede usarse: el usuario no es válido o está fuera de combate.";
        }

        // Si no se pasa objetivo, se beneficia el propio usuario
        Combatiente beneficiado = (objetivo != null) ? objetivo : usuario;

        if (!beneficiado.estaVivo()) {
            return "No hay un objetivo válido para " + getNombre() + ".";
        }

        beneficiado.curar(reduccion);
        String aQuien = (beneficiado == usuario) ? "sí mismo(a)" : beneficiado.getNombre();

        return usuario.getNombre() + " usó " + getNombre() +
               " para proteger/curar a " + aQuien +
               " (+" + reduccion + " vida).";
    }
}
