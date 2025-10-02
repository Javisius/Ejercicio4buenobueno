import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase base para cualquier personaje en batalla.
 * Atributos comunes: nombre, vida, ataque, inventario, habilidades.
 * No imprime en consola. Devuelve mensajes para que los muestre Main.
 */
public class Combatiente {

    // --- Atributos ---
    private String nombre;
    private int vida;
    private int ataque;

    // Todos los combatientes pueden tener ítems y habilidades
    private final List<Item> inventario;
    private final List<HabilidadEspecial> habilidades;

    // --- Constructores ---
    public Combatiente(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = Math.max(0, vida);
        this.ataque = Math.max(0, ataque);
        this.inventario = new ArrayList<>();
        this.habilidades = new ArrayList<>();
    }

    // --- Getters / Setters básicos ---
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    public int getVida() {
        return vida;
    }

    /** Ajusta vida (no negativa). */
    public void setVida(int nuevaVida) {
        this.vida = Math.max(0, nuevaVida);
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int nuevoAtaque) {
        this.ataque = Math.max(0, nuevoAtaque);
    }

    // --- Estado ---
    public boolean estaVivo() {
        return vida > 0;
    }

    
    public String recibirDanio(int cantidad) {
        int danio = Math.max(0, cantidad);
        if (!estaVivo()) {
            return getNombre() + " ya está fuera de combate.";
        }
        vida = Math.max(0, vida - danio);
        return getNombre() + " recibió " + danio + " de daño. Vida: " + vida + ".";
    }

    
    public String atacar(Combatiente objetivo) {
        if (!estaVivo()) {
            return getNombre() + " no puede atacar; está fuera de combate.";
        }
        if (objetivo == null || !objetivo.estaVivo()) {
            return getNombre() + " no tiene un objetivo válido.";
        }
        int danio = Math.max(1, this.ataque); // asegura al menos 1 punto si tiene ataque 0
        String resultado = objetivo.recibirDanio(danio);
        return getNombre() + " atacó a " + objetivo.getNombre() + " por " + danio + " de daño. " + resultado;
    }

    // --- Inventario (Ítems) ---
    public List<Item> getInventario() {
        return Collections.unmodifiableList(inventario);
    }

    public void agregarItem(Item item) {
        if (item != null) {
            inventario.add(item);
        }
    }

    
    public String usarItem(int indice, Combatiente objetivo) {
        if (!estaVivo()) {
            return getNombre() + " no puede usar ítems; está fuera de combate.";
        }
        if (indice < 0 || indice >= inventario.size()) {
            return "Ítem inválido.";
        }
        Item item = inventario.get(indice);
        String msg = item.usar(this, objetivo);
        // Si el ítem se quedó sin usos, lo quitamos
        if (!item.tieneUsos()) {
            inventario.remove(indice);
        }
        return msg;
    }

    // --- Habilidades ---
    public List<HabilidadEspecial> getHabilidades() {
        return Collections.unmodifiableList(habilidades);
    }

    public void agregarHabilidad(HabilidadEspecial habilidad) {
        if (habilidad != null) {
            habilidades.add(habilidad);
        }
    }

    
    public String usarHabilidad(int indice, Combatiente objetivo) {
        if (!estaVivo()) {
            return getNombre() + " no puede usar habilidades; está fuera de combate.";
        }
        if (indice < 0 || indice >= habilidades.size()) {
            return "Habilidad inválida.";
        }
        HabilidadEspecial h = habilidades.get(indice);
        return h.aplicar(this, objetivo);
    }

    // --- Mensajes para el simulador ---
    public String mensajeInicio() {
        return getNombre() + ": ¡Estoy listo(a) para la batalla!";
    }

    public String mensajeFinal() {
        if (estaVivo()) {
            return getNombre() + ": ¡He ganado!";
        } else {
            return getNombre() + ": He caído...";
        }
    }

    // --- Utilidades para ítems/habilidades ---
    /** Cura vida positiva (sin límite superior definido). */
    public void curar(int puntos) {
        if (puntos > 0) {
            this.vida += puntos;
        }
    }

    @Override
    public String toString() {
        return "Combatiente{" +
                "nombre='" + nombre + '\'' +
                ", vida=" + vida +
                ", ataque=" + ataque +
                ", inventario=" + inventario.size() +
                ", habilidades=" + habilidades.size() +
                '}';
    }
}
