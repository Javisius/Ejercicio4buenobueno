/**
 * Subclase de Combatiente orientada a resistencia.
 * Aporta el atributo "armadura" para mitigar daño al recibir golpes.
 */
public class Guerrero extends Combatiente {

    private int armadura;

    // --- Constructor ---
    public Guerrero(String nombre, int vida, int ataque, int armadura) {
        super(nombre, vida, ataque);
        this.armadura = Math.max(0, armadura);
    }

    // --- Getters / Setters ---
    public int getArmadura() {
        return armadura;
    }

    public void setArmadura(int valor) {
        this.armadura = Math.max(0, valor);
    }

    /**
     * Mitiga el daño recibido usando la armadura.
     * No imprime: devuelve un mensaje para el registro de acciones.
     */
    @Override
    public String recibirDanio(int cantidad) {
        if (!estaVivo()) {
            return getNombre() + " ya está fuera de combate.";
        }

        int bruto = Math.max(0, cantidad);
        int bloqueado = Math.min(bruto, armadura);
        int mitigado = Math.max(0, bruto - armadura);

        int nuevaVida = Math.max(0, getVida() - mitigado);
        setVida(nuevaVida);

        return getNombre() + " bloqueó " + bloqueado + " con su armadura. " +
               "Recibió " + mitigado + " de daño. Vida: " + getVida() + ".";
    }

    @Override
    public String mensajeInicio() {
        return getNombre() + ": ¡Por honor y acero!";
    }

    @Override
    public String toString() {
        return "Guerrero{nombre='" + getNombre() + "', vida=" + getVida() +
               ", ataque=" + getAtaque() + ", armadura=" + armadura + "}";
    }
}
