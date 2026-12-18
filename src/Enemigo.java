import java.util.Random;

enum TipoEnemigo {
    NORMAL,
    FINAL
}

class Enemigo extends Jugador {
    private boolean golpeCritico;
    private final TipoEnemigo tipo;
    private final Random random;
    
    public Enemigo(String nombre, TipoEnemigo tipo, Random random) {
        super(nombre, random);
        this.tipo = tipo;
        this.random = random;
    }

    @Override
    int calcularDano(Jugador jugador) {
        int dano = super.calcularDano(jugador);
        golpeCritico = random.nextInt(1, 101) <= probabilidadCritico();
        if (golpeCritico) {
            dano *= 2;
        }
        return dano;
    }

    int probabilidadCritico() {
    	switch(this.tipo) {
    	case NORMAL -> {
    		return 25;
    	}
    	case FINAL -> { return 40;
    	}
    	default -> {
    		return 0;
    	}
    	}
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
        this("Enemigo Final", new Random());
    }

    public EnemigoFinal(Random random) {
        this("Enemigo Final", random);
    }

    public EnemigoFinal(String nombre, Random random) {
        super(nombre, TipoEnemigo.FINAL, random);
        establecerVidaMaxima(2000);
    }
}
