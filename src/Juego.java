import java.util.Random;

enum TipoAtaque {
    NORMAL,
    ARCO
}

class Jugador {
    private static final int LONGITUD_BARRA = 10;

    private final String nombre;

    final Random random = new Random();

    private int ataque;
    private int defensa;
    private int vitalidad;
    private int vidaMax;

    public Jugador(String nombre) {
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
        vitalidad = Math.max(0, vitalidad - dano);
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

    @Override
    public String toString() {
        return String.format("Nombre: %-14s\s|\sAtaque: %-3d\s|\sDefensa: %d",
                nombre, ataque, defensa);
    }

    String mostrarVida() {
        String cadena = "";
        cadena += String.format("Vida: [%d/%d]\s", vitalidad, vidaMax);
        int longitudBarraVida =(int) Math.ceil((double) vitalidad / vidaMax * LONGITUD_BARRA);
        cadena += "*".repeat(longitudBarraVida) + "-".repeat(LONGITUD_BARRA - longitudBarraVida);
        return cadena;
    }

}

class User extends Jugador {
    private static final String ER_NOMBRE = "[A-Z][a-z]{0,6}";

    private int cantidadPocion = 3;
    private int experiencia;
    private int nivel;

    static boolean verificarNombre(String nombre) {
        return nombre.matches(ER_NOMBRE);
    }

    public User(String nombre) {
        super(nombre);
    }

    @Override
    public String toString() {
        return String.format(
                """
                Nombre: %-14s\s|\sAtaque: %-3d\s|\sDefensa: %d\s|\sPociones: %d\s|\sNivel: %d\s|\sExperiencia: %d""",
                getNombre(), getAtaque(), getDefensa(), cantidadPocion, nivel, experiencia);
    }

    String defenderse(Enemigo enemigo) {
        cantidadPocion++;
        int dano = enemigo.calcularDano(this) / 2;
        recibirDano(dano);
        String critico = enemigo.fueGolpeCritico() ? " El enemigo hizo un golpe crítico." : "";
        return "Te defiendes, recibes la mitad del daño y ganas una poción." + critico;
    }

    boolean tienePociones() {
        return cantidadPocion > 0;
    }

    String usarPocion() {
        if (!tienePociones()) {
            return "No te quedan pociones.";
        }
        cantidadPocion--;
        curar(100);
        return "Has usado una poción y recuperado 100 de vida.";
    }

    void anadirNivel() {
        this.nivel++;
        IO.println("¡Has subido al nivel " + this.nivel + "!");
        int randomBonus = random.nextInt(1, 5);
        switch (randomBonus) {
            case 1 -> {
                duplicarAtaque();
                IO.println("Tu ataque se ha duplicado");
            }
            case 2 -> {
                duplicarDefensa();
                IO.println("Tu defensa se ha duplicado");
            }
            case 3 -> {
                restaurarVida();
                IO.println("Tu vitalidad se ha recuperado completamente");
            }
            case 4 -> {
                cantidadPocion++;
                IO.println("Has recibido una poción");
            }
        }
    }

    void anadirExperiencia() {
        experiencia += 50;
        if (experiencia >= 100) {
            experiencia-=100;
            anadirNivel();
        }
    }

    String usarArco(Jugador objetivo) {
        int randomDano = random.nextInt(0, 100);
        if (randomDano <= 74) {
            int randomDanoCritico = random.nextInt(0, 100);
            if (randomDanoCritico <= 29) {
                int dano = getAtaque() - objetivo.getDefensa();
                dano *= 2;
                objetivo.recibirDano(dano);
                return "¡Disparo crítico con el arco!";
            } else {
                objetivo.recibirDano(calcularDano(objetivo));
                return "Has acertado un disparo con el arco.";
            }
        }
        return "El disparo con el arco ha fallado.";
    }

}

class Enemigo extends Jugador {
    private boolean golpeCritico;

    public Enemigo(String nombre) {
        super(nombre);
    }

    int calcularDano(Jugador jugador) {
        int dano = super.calcularDano(jugador);
        golpeCritico = random.nextInt(1, 101) <= probabilidadCritico();
        if (golpeCritico) {
            dano *= 2;
        }
        return dano;
    }

    int probabilidadCritico() {
        return 25;
    }

    boolean fueGolpeCritico() {
        return golpeCritico;
    }

    @Override
    String atacar(Jugador objetivo) {
        objetivo.recibirDano(calcularDano(objetivo));
        String critico = golpeCritico ? " ¡Golpe crítico!" : "";
        return getNombre() + " ataca a " + objetivo.getNombre() + "." + critico;
    }

}

class EnemigoFinal extends Enemigo {
    public EnemigoFinal() {
        super("Enemigo Final");
        establecerVidaMaxima(2000);
    }

    @Override
    int probabilidadCritico() {
        return 40;
    }

}

class Menu {
    private User user;
    private int numeroEnemigo = 1;
    private Enemigo bot = new Enemigo(String.format("Enemigo %d", numeroEnemigo));
    private boolean juegoTerminado;
    private String mensajesTurno;

    void verEstatisticasDeJugadores() {
        IO.println("________________________");
        IO.println(user);
        IO.println(user.mostrarVida());
        IO.println("-------------------------------------------");
        IO.println(bot);
        IO.println(bot.mostrarVida());
        IO.println("________________________");
    }

    int leerAccion() {
        String menu = """
        	Elige una acción:
        	0 - Atacar
        	1 - Defenderse
        	""";

        if (user.tienePociones()) {
            menu += "2 - Usar poción\n";
        }

        menu += """
        	3 - Usar arco
        	4 - Salir
        	Opción:\s""";

        return Integer.parseInt(IO.readln(menu));
    }

    boolean jugadorHaPerdido() {
        if (!user.estaVivo()) {
            IO.println("Has perdido. Tu vitalidad ha llegado a cero.");
            return true;
        }
        return false;
    }

    void atacar(TipoAtaque tipo) {
        switch (tipo) {
            case NORMAL -> mensajesTurno = user.atacar(bot);
            case ARCO -> mensajesTurno = user.usarArco(bot);
        }

        if (bot.estaVivo()) {
            mensajesTurno += "\n" + bot.atacar(user);
            return;
        }

        user.anadirExperiencia();
        if (numeroEnemigo == 10) {
            IO.println("Felicidades! Has derrotado al enemigo final.");
            juegoTerminado = true;
            return;
        }

        IO.println("Has derrotado al enemigo!");
        numeroEnemigo++;
        if (numeroEnemigo == 10) {
            bot = new EnemigoFinal();
        } else {
            bot = new Enemigo(String.format("Enemigo %d", numeroEnemigo));
        }
    }

    void usarPocion() {
        if (user.tienePociones()) {
            mensajesTurno = user.usarPocion() + "\n" + bot.atacar(user);
        } else {
            mensajesTurno = user.usarPocion();
        }
    }

    void mostrarMensajesTurno() {
        IO.println("Acciones del turno:");
        IO.println(mensajesTurno);
    }

    void jugar() {
        int action;
        do {
            action = leerAccion();
            switch (action) {
                case 0 -> atacar(TipoAtaque.NORMAL);
                case 1 -> mensajesTurno = user.defenderse(bot);
                case 2 -> usarPocion();
                case 3 -> atacar(TipoAtaque.ARCO);
                case 4 -> IO.println("Juego terminado.");
                default -> IO.println("Opción no válida.");
            }

            if (action >= 0 && action <= 3) {
                verEstatisticasDeJugadores();
                mostrarMensajesTurno();
                if (jugadorHaPerdido()) {
                    action = 4;
                }
            }
        } while (action != 4 && !juegoTerminado);
    }

    void start() {
        String nombreDeUsario = "";
        do {
            nombreDeUsario = IO.readln("Dime tu nombre: ");
        } while(!User.verificarNombre(nombreDeUsario));
        user = new User(nombreDeUsario);
        verEstatisticasDeJugadores();
        jugar();
    }

}

public class Juego {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.start();
    }
}
