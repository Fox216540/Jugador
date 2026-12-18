import java.util.Random;

class Menu {
    private final Random random;
    private final User user;
    private int numeroEnemigo = 1;
    private Enemigo enemigo;
    private boolean juegoTerminado;
    private boolean victoria;
    private String mensajeTurno = "";

    Menu(String nombreUsuario, Random random) {
        this.random = random;
        this.user = new User(nombreUsuario, random);
        this.enemigo = crearEnemigo();
    }

    private Enemigo crearEnemigo() {
        if (numeroEnemigo == 10) {
            return new EnemigoFinal(String.format("Enemigo %d", numeroEnemigo), random);
        }
        return new Enemigo(String.format("Enemigo %d", numeroEnemigo), TipoEnemigo.NORMAL, random);
    }

    String atacar(TipoAtaque tipo) {
        if (juegoTerminado) {
            return "La partida ya terminó.";
        }

        mensajeTurno = tipo == TipoAtaque.ARCO
                ? user.usarArco(enemigo, random)
                : user.atacar(enemigo);

        if (!enemigo.estaVivo()) {
            mensajeTurno += "\nHas derrotado a " + enemigo.getNombre() + ".\n";
            mensajeTurno += user.anadirExperiencia(random);
            if (numeroEnemigo == 10) {
                juegoTerminado = true;
                victoria = true;
                mensajeTurno += "\n¡Felicidades! Has derrotado al enemigo final.";
            } else {
                numeroEnemigo++;
                enemigo = crearEnemigo();
                mensajeTurno += "\nAparece " + enemigo.getNombre() + ".";
            }
            return mensajeTurno;
        }

        return recibirContraataque(mensajeTurno);
    }

    String defenderse() {
        if (juegoTerminado) {
            return "La partida ya terminó.";
        }
        mensajeTurno = user.defenderse(enemigo);
        if (!user.estaVivo()) {
            juegoTerminado = true;
            mensajeTurno += "\nHas perdido. Tu vida ha llegado a cero.";
        }
        return mensajeTurno;
    }

    String usarPocion() {
        if (juegoTerminado) {
            return "La partida ya terminó.";
        }
        if (!user.tienePociones()) {
            mensajeTurno = user.usarPocion();
            return mensajeTurno;
        }
        return recibirContraataque(user.usarPocion());
    }

    private String recibirContraataque(String mensaje) {
        if (enemigo.estaVivo() && user.estaVivo()) {
            mensaje += "\n" + enemigo.atacar(user);
        }
        if (!user.estaVivo()) {
            juegoTerminado = true;
            mensaje += "\nHas perdido. Tu vida ha llegado a cero.";
        }
        mensajeTurno = mensaje;
        return mensajeTurno;
    }

    User getUser() {
        return user;
    }

    Enemigo getEnemigo() {
        return enemigo;
    }

    int getNumeroEnemigo() {
        return numeroEnemigo;
    }

    boolean estaTerminado() {
        return juegoTerminado;
    }

    boolean haGanado() {
        return victoria;
    }
}

public class Juego {
    public static void main(String[] args) {
        JuegoWindow.main(args);
    }
}
