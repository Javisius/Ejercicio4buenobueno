/**
 * Subclase de Combatiente enfocada en agilidad.
 * Aporta el atributo "evasion" para intentar esquivar ataques.
 */
public class Explorador extends Combatiente {

    // Porcentaje de evasión (0 a 100)
    private int evasion;

    // --- Constructor ---
    public Explorador(String nombre, int vida, int ataque, int evasion) {
        super(nombre, vida, ataque);
        setEvasion(evasion);
    }

    // --- Getters / Setters ---
    public int getEvasion() {
        return evasion;
    }

    public void setEvasion(int valor) {
        // clamp 0..100
        if (valor < 0) valor = 0;
        if (valor > 100) valor = 100;
        this.evasion = valor;
    }

    /**
     * Intenta esquivar el ataque según el % de evasion.
     * Si falla, aplica daño normal (usa la lógica de la superclase).
     */
    @Override
    public String recibirDanio(int cantidad) {
        if (!estaVivo()) {
            return getNombre() + " ya está fuera de combate.";
        }
        // Probabilidad simple de esquivar
        boolean esquiva = Math.random() * 100 < evasion;
        if (esquiva) {
            return getNombre() + " esquivó el ataque. Vida: " + getVida() + ".";
        }
        // Si no esquiva, daño normal
        return super.recibirDanio(cantidad);
    }

    @Override
    public String mensajeInicio() {
        return getNombre() + ": ¡Nadie me alcanzará!";
    }

    @Override
    public String toString() {
        return "Explorador{nombre='" + getNombre() + "', vida=" + getVida() +
               ", ataque=" + getAtaque() + ", evasion=" + evasion + "%}";
    }
}
