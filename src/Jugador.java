import java.util.Random;

class Jugador {
    private static final int LONGITUD_BARRA = 10;

    private final String nombre;

    private int ataque;
    private int defensa;
    private int vitalidad;
    private int vidaMax;

    public Jugador(String nombre, Random random) {
        this.nombre = nombre;
        this.ataque = random.nextInt(51, 101);
        this.defensa = random.nextInt(1, 51);
        this.vidaMax = 500;
        this.vitalidad = vidaMax;
    }

    String atacar(Jugador objetivo) {
        objetivo.recibirDano(calcularDano(objetivo));
        return nombre + " ataca a " + objetivo.nombre + ".";
    }

    int calcularDano(Jugador objetivo) {
        return ataque - objetivo.defensa;
    }

    void recibirDano(int dano) {
        vitalidad = Math.max(0, vitalidad - Math.max(0, dano));
    }

    boolean estaVivo() {
        return vitalidad > 0;
    }

    int getAtaque() {
        return ataque;
    }

    int getDefensa() {
        return defensa;
    }

    int getVitalidad() {
        return vitalidad;
    }

    int getVidaMaxima() {
        return vidaMax;
    }

    String getNombre() {
        return nombre;
    }

    void duplicarAtaque() {
        ataque *= 2;
    }

    void duplicarDefensa() {
        defensa *= 2;
    }

    void restaurarVida() {
        vitalidad = vidaMax;
    }

    void curar(int cantidad) {
        vitalidad += cantidad;
        if (vitalidad > vidaMax) {
            vitalidad = vidaMax;
        }
    }

    void establecerVidaMaxima(int vidaMax) {
        this.vidaMax = vidaMax;
        restaurarVida();
    }

    String mostrarVida() {
        int longitudVida = (int) Math.ceil((double) vitalidad / vidaMax * LONGITUD_BARRA);
        return String.format("Vida: %d/%d [%s%s]", vitalidad, vidaMax,
                "*".repeat(longitudVida), "-".repeat(LONGITUD_BARRA - longitudVida));
    }
    
    int getVidaSobreCien() {
        return (int) ((long) vitalidad * 100 / vidaMax);
    }

    @Override
    public String toString() {
        return String.format("Nombre: %-14s | Ataque: %-3d | Defensa: %d",
                nombre, ataque, defensa);
    }

}
