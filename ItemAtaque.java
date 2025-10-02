/**
 * Ítem ofensivo: aumenta el ataque del usuario.
 * Versión simple: el aumento es permanente (fácil de probar).
 * No imprime en consola; devuelve un mensaje para que lo muestre Main.
 */
public class ItemAtaque extends Item {

    private int bonusAtaque;

    public ItemAtaque(String nombre, String descripcion, int cantidad, int bonusAtaque) {
        super(nombre, descripcion, cantidad);
        this.bonusAtaque = Math.max(0, bonusAtaque);
    }

    public int getBonusAtaque() { return bonusAtaque; }

    public void setBonusAtaque(int valor) {
        this.bonusAtaque = Math.max(0, valor);
    }

    @Override
    public String usar(Combatiente usuario, Combatiente objetivo) {
        if (!tieneUsos()) return "El ítem no tiene usos.";
        if (usuario == null) return "No hay un usuario válido para el ítem.";
        if (!consumir()) return "El ítem no tiene usos.";

        int antes = usuario.getAtaque();
        usuario.setAtaque(antes + bonusAtaque);

        return usuario.getNombre() + " usó " + getNombre() +
               " y aumentó su ataque en " + bonusAtaque +
               " (de " + antes + " a " + usuario.getAtaque() + ").";
    }
}