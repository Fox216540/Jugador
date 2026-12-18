import java.util.Random;

enum TipoAtaque {
    NORMAL,
    ARCO
}

class User extends Jugador {
    private static final String ER_NOMBRE = "[A-Z][a-z]{0,6}";

    private int cantidadPocion = 3;
    private int experiencia;
    private int nivel;

    static boolean verificarNombre(String nombre) {
        return nombre != null && nombre.matches(ER_NOMBRE);
    }

    public User(String nombre, Random random) {
        super(nombre, random);
    }

    public int getCantidadPocion() {
    	return this.cantidadPocion;
    }
    
    public int getExperiencia() {
    	return this.experiencia;
    }
    
    public int getNivel() {
    	return this.nivel;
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

    String anadirNivel(Random random) {
        this.nivel++;
        int randomBonus = random.nextInt(1, 5);
        String bonus;
        switch (randomBonus) {
            case 1 -> {
                duplicarAtaque();
                bonus = "Tu ataque se ha duplicado.";
            }
            case 2 -> {
                duplicarDefensa();
                bonus = "Tu defensa se ha duplicado.";
            }
            case 3 -> {
                restaurarVida();
                bonus = "Tu vida se ha recuperado completamente.";
            }
            default -> {
                cantidadPocion++;
                bonus = "Has recibido una poción.";
            }
        }
        return "¡Has subido al nivel " + nivel + "! " + bonus;
    }

    String anadirExperiencia(Random random) {
        experiencia += 50;
        if (experiencia >= 100) {
            experiencia-=100;
            return "Obtienes 50 puntos de experiencia. " + anadirNivel(random);
        }
        return "Obtienes 50 puntos de experiencia.";
    }

    String usarArco(Jugador objetivo, Random random) {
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
