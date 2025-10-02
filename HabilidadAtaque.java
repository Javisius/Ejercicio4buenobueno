/**
 * Habilidad ofensiva: suma daño extra al ataque del usuario.
 * No imprime en consola; devuelve un mensaje para que lo muestre Main.
 */
public class HabilidadAtaque extends HabilidadEspecial {

    private int danoExtra;

    public HabilidadAtaque(String nombre, String descripcion, int danoExtra) {
        super(nombre, descripcion);
        this.danoExtra = Math.max(0, danoExtra);
    }

    public int getDanoExtra() { return danoExtra; }

    public void setDanoExtra(int valor) {
        this.danoExtra = Math.max(0, valor);
    }

    @Override
    public String aplicar(Combatiente usuario, Combatiente objetivo) {
        if (usuario == null || !usuario.estaVivo()) {
            return "La habilidad no puede usarse: el usuario no es válido o está fuera de combate.";
        }
        if (objetivo == null || !objetivo.estaVivo()) {
            return "No hay un objetivo válido para " + getNombre() + ".";
        }

        int total = Math.max(1, usuario.getAtaque() + danoExtra);
        String resultado = objetivo.recibirDanio(total);

        return usuario.getNombre() + " usó " + getNombre() +
               " sobre " + objetivo.getNombre() +
               " (+ " + danoExtra + " daño extra). " + resultado;
    }
}
