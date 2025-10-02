/**
 * Clase base (abstracta) para cualquier ítem.
 * No imprime en consola; devuelve mensajes como String para que los muestre Main.
 */
public abstract class Item {

    // Atributos
    private final String nombre;
    private final String descripcion;
    private int cantidad;

    // Constructor
    public Item(String nombre, String descripcion, int cantidad) {
        this.nombre = (nombre == null) ? "" : nombre;
        this.descripcion = (descripcion == null) ? "" : descripcion;
        this.cantidad = Math.max(0, cantidad);
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public int getCantidad() { return cantidad; }

    /** ¿Quedan usos? */
    public boolean tieneUsos() { return cantidad > 0; }

    /** Consume 1 uso si hay. Devuelve true si logró consumir. */
    protected boolean consumir() {
        if (cantidad > 0) {
            cantidad--;
            return true;
        }
        return false;
    }

    
    public abstract String usar(Combatiente usuario, Combatiente objetivo);

    @Override
    public String toString() {
        return "Item{nombre='" + nombre + "', cantidad=" + cantidad + "}";
    }
}
