/**
 * Clase base (abstracta) para cualquier habilidad especial.
 * No imprime en consola; devuelve mensajes como String.
 */
public abstract class HabilidadEspecial {

    // --- Atributos inmutables ---
    private final String nombre;
    private final String descripcion;

    // --- Constructor ---
    public HabilidadEspecial(String nombre, String descripcion) {
        this.nombre = (nombre == null) ? "" : nombre;
        this.descripcion = (descripcion == null) ? "" : descripcion;
    }

    // --- Getters ---
    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    
    public abstract String aplicar(Combatiente usuario, Combatiente objetivo);

    @Override
    public String toString() {
        return "HabilidadEspecial{nombre='" + nombre + "', descripcion='" + descripcion + "'}";
    }
}
