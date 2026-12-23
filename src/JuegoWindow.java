import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.BasicStroke;
import java.awt.event.ActionListener;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.util.Random;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;

public class JuegoWindow {
    private static final Color FONDO = new Color(16, 16, 17);
    private static final Color TARJETA = new Color(29, 28, 29);
    private static final Color SUPERFICIE = new Color(43, 41, 42);
    private static final Color TEXTO = new Color(247, 246, 244);
    private static final Color TEXTO_SECUNDARIO = new Color(177, 174, 174);
    private static final Color ACENTO_JUGADOR = new Color(230, 25, 43);
    private static final Color ACENTO_ENEMIGO = new Color(231, 228, 226);
    private static final Color VIDA_JUGADOR = new Color(230, 25, 43);
    private static final Color VIDA_ENEMIGO = new Color(230, 25, 43);

    private final Random random = new Random();
    private JFrame frame;
    private Menu juego;

    private JLabel lblEstado;
    private JLabel lblNumeroEnemigo;
    private JLabel lblNombreUsuario;
    private JLabel lblAtaqueUsuario;
    private JLabel lblDefensaUsuario;
    private JLabel lblNivelUsuario;
    private JLabel lblExperienciaUsuario;
    private JLabel lblPocionesUsuario;
    private JLabel lblVidaUsuario;
    private JLabel iconoUsuario;
    private JProgressBar barraVidaUsuario;

    private JLabel lblNombreEnemigo;
    private JLabel lblAtaqueEnemigo;
    private JLabel lblDefensaEnemigo;
    private JLabel lblVidaEnemigo;
    private JLabel iconoEnemigo;
    private JProgressBar barraVidaEnemigo;

    private JButton btnAtacar;
    private JButton btnDefenderse;
    private JButton btnUsarPocion;
    private JButton btnUsarArco;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JuegoWindow window = new JuegoWindow();
            if (window.frame != null) {
                window.frame.setVisible(true);
            }
        });
    }

    public JuegoWindow() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Combate");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String nombre = pedirNombre();
        if (nombre == null) {
            frame.dispose();
            frame = null;
            return;
        }

        juego = new Menu(nombre, random);
        construirInterfaz();
        actualizarInterfaz("Comienza el combate contra " + juego.getEnemigo().getNombre() + ".");

        frame.setSize(1000, 700);
        frame.setMinimumSize(new Dimension(860, 600));
        frame.setLocationRelativeTo(null);
    }

    private String pedirNombre() {
        while (true) {
            String nombre = JOptionPane.showInputDialog(
                    frame,
                    "Introduce tu nombre (una mayúscula seguida de hasta seis minúsculas):",
                    "Nuevo juego",
                    JOptionPane.PLAIN_MESSAGE);
            if (nombre == null) {
                return null;
            }
            if (User.verificarNombre(nombre)) {
                return nombre;
            }
            JOptionPane.showMessageDialog(
                    frame,
                    "El nombre debe empezar con mayúscula y tener como máximo 7 letras.",
                    "Nombre no válido",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void construirInterfaz() {
        JPanel contenido = new JPanel(new BorderLayout(0, 14));
        contenido.setBackground(FONDO);
        contenido.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        contenido.add(crearCabecera(), BorderLayout.NORTH);

        JPanel combate = new JPanel(new GridLayout(1, 2, 14, 0));
        combate.setOpaque(false);
        combate.add(crearPanelUsuario());
        combate.add(crearPanelEnemigo());
        contenido.add(combate, BorderLayout.CENTER);

        contenido.add(crearPanelAcciones(), BorderLayout.SOUTH);
        frame.setContentPane(contenido);
    }

    private JPanel crearCabecera() {
        JPanel cabecera = new JPanel(new BorderLayout(12, 8));
        cabecera.setOpaque(false);

        JLabel titulo = new JLabel("COMBATE");
        titulo.setForeground(TEXTO);
        titulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD | Font.ITALIC, 24));
        cabecera.add(titulo, BorderLayout.WEST);

        lblNumeroEnemigo = new JLabel();
        lblNumeroEnemigo.setForeground(TEXTO);
        lblNumeroEnemigo.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));
        cabecera.add(lblNumeroEnemigo, BorderLayout.EAST);
        cabecera.setBorder(BorderFactory.createMatteBorder(0, 0, 4, 0,
                ACENTO_JUGADOR));
        return cabecera;
    }

    private JPanel crearPanelUsuario() {
        JPanel tarjeta = crearTarjeta(ACENTO_JUGADOR, false);

        JPanel identificacion = crearColumnaTransparente();
        identificacion.add(crearEtiquetaCategoria("UNIDAD ALIADA", ACENTO_JUGADOR));
        identificacion.add(javax.swing.Box.createVerticalStrut(4));
        lblNombreUsuario = crearNombrePersonaje();
        identificacion.add(lblNombreUsuario);

        JPanel estadisticas = crearColumnaTransparente();
        lblAtaqueUsuario = crearEtiquetaEstadistica();
        lblDefensaUsuario = crearEtiquetaEstadistica();
        lblNivelUsuario = crearEtiquetaEstadistica();
        lblExperienciaUsuario = crearEtiquetaEstadistica();
        lblPocionesUsuario = crearEtiquetaEstadistica();
        agregarEstadisticas(estadisticas, lblAtaqueUsuario, lblDefensaUsuario,
                lblNivelUsuario, lblExperienciaUsuario, lblPocionesUsuario);
        
        iconoUsuario = crearEspacioSvg("jugador", ACENTO_JUGADOR);
        int ancho = iconoUsuario.getPreferredSize().width;
        int alto = iconoUsuario.getPreferredSize().height;
        ImageIcon icon = IconPNG.getIcon(TipoIcon.USER, ancho, alto);
        iconoUsuario.setIcon(icon);
        
        JPanel contenido = new JPanel(new BorderLayout(14, 0));
        contenido.setOpaque(false);
        contenido.add(iconoUsuario, BorderLayout.WEST);
        JPanel detalles = new JPanel(new BorderLayout(0, 12));
        detalles.setOpaque(false);
        detalles.add(identificacion, BorderLayout.NORTH);
        detalles.add(estadisticas, BorderLayout.CENTER);
        contenido.add(detalles, BorderLayout.CENTER);

        barraVidaUsuario = crearBarraVida(VIDA_JUGADOR);
        lblVidaUsuario = crearEtiquetaVida();

        tarjeta.add(contenido, BorderLayout.CENTER);
        tarjeta.add(crearPanelSalud(barraVidaUsuario, lblVidaUsuario), BorderLayout.SOUTH);
        return tarjeta;
    }

    private JPanel crearPanelEnemigo() {
        JPanel tarjeta = crearTarjeta(ACENTO_ENEMIGO, true);

        JPanel identificacion = crearColumnaTransparente();
        identificacion.add(crearEtiquetaCategoria("CONTACTO HOSTIL", ACENTO_ENEMIGO));
        identificacion.add(javax.swing.Box.createVerticalStrut(4));
        lblNombreEnemigo = crearNombrePersonaje();
        identificacion.add(lblNombreEnemigo);

        JPanel estadisticas = crearColumnaTransparente();
        lblAtaqueEnemigo = crearEtiquetaEstadistica();
        lblDefensaEnemigo = crearEtiquetaEstadistica();
        agregarEstadisticas(estadisticas, lblAtaqueEnemigo, lblDefensaEnemigo);

        iconoEnemigo = crearEspacioSvg("enemigo", ACENTO_ENEMIGO);
        iconoEnemigo.setBorder(null);
        int ancho = iconoEnemigo.getPreferredSize().width;
        int alto = iconoEnemigo.getPreferredSize().height;
        ImageIcon icon = IconPNG.getIcon(null, ancho, alto);
        iconoEnemigo.setIcon(icon);
        JPanel contenido = new JPanel(new BorderLayout(14, 0));
        contenido.setOpaque(false);
        JPanel detalles = new JPanel(new BorderLayout(0, 12));
        detalles.setOpaque(false);
        detalles.add(identificacion, BorderLayout.NORTH);
        detalles.add(estadisticas, BorderLayout.CENTER);
        contenido.add(detalles, BorderLayout.CENTER);
        contenido.add(iconoEnemigo, BorderLayout.EAST);

        barraVidaEnemigo = crearBarraVida(VIDA_ENEMIGO);
        lblVidaEnemigo = crearEtiquetaVida();

        tarjeta.add(contenido, BorderLayout.CENTER);
        tarjeta.add(crearPanelSalud(barraVidaEnemigo, lblVidaEnemigo), BorderLayout.SOUTH);
        return tarjeta;
    }

    private JPanel crearPanelAcciones() {
        JPanel acciones = new JPanel(new BorderLayout(0, 10));
        acciones.setOpaque(false);

        lblEstado = new JLabel(" ");
        lblEstado.setForeground(TEXTO_SECUNDARIO);
        lblEstado.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        lblEstado.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(2, 0, 0, 0, ACENTO_JUGADOR),
                BorderFactory.createEmptyBorder(10, 0, 2, 0)));
        acciones.add(lblEstado, BorderLayout.NORTH);

        JPanel grupoAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        grupoAcciones.setOpaque(false);
        btnAtacar = crearBoton("ATACAR", ACENTO_JUGADOR,
                FONDO, new Dimension(152, 44),
                event -> ejecutarAccion(TipoAtaque.NORMAL));
        btnDefenderse = crearBoton("DEFENDERSE", TARJETA, TEXTO,
                new Dimension(132, 44), event -> {
            actualizarInterfaz(juego.defenderse());
            actualizarBotones();
        });
        btnUsarPocion = crearBoton("POCIÓN", TARJETA, TEXTO,
                new Dimension(116, 44), event -> {
            actualizarInterfaz(juego.usarPocion());
            actualizarBotones();
        });
        btnUsarArco = crearBoton("ARCO", TARJETA, TEXTO,
                new Dimension(108, 44), event -> ejecutarAccion(TipoAtaque.ARCO));

        grupoAcciones.add(btnAtacar);
        grupoAcciones.add(btnDefenderse);
        grupoAcciones.add(btnUsarPocion);
        grupoAcciones.add(btnUsarArco);
        acciones.add(grupoAcciones, BorderLayout.CENTER);

        JButton btnSalir = crearBoton("SALIR", FONDO, TEXTO_SECUNDARIO,
                new Dimension(92, 44), event -> frame.dispose());
        acciones.add(btnSalir, BorderLayout.EAST);
        return acciones;
    }

    private JPanel crearTarjeta(Color acento, boolean bordeDerecho) {
        PanelCortado tarjeta = new PanelCortado(new BorderLayout(0, 18), acento, bordeDerecho);
        tarjeta.setBackground(TARJETA);
        tarjeta.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        return tarjeta;
    }

    private JPanel crearColumnaTransparente() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        return panel;
    }

    private JLabel crearEtiquetaCategoria(String texto, Color acento) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setForeground(acento);
        etiqueta.setFont(new Font(Font.SANS_SERIF, Font.BOLD | Font.ITALIC, 11));
        return etiqueta;
    }

    private JLabel crearNombrePersonaje() {
        JLabel etiqueta = new JLabel();
        etiqueta.setForeground(TEXTO);
        etiqueta.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        return etiqueta;
    }

    private JLabel crearEtiquetaEstadistica() {
        JLabel etiqueta = new JLabel();
        etiqueta.setForeground(TEXTO_SECUNDARIO);
        etiqueta.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        etiqueta.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        return etiqueta;
    }

    private JLabel crearEtiquetaVida() {
        JLabel etiqueta = crearEtiquetaEstadistica();
        etiqueta.setForeground(TEXTO);
        etiqueta.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        return etiqueta;
    }

    private void agregarEstadisticas(JPanel panel, JLabel... etiquetas) {
        for (JLabel etiqueta : etiquetas) {
            panel.add(etiqueta);
        }
    }

    private JLabel crearEspacioSvg(String personaje, Color acento) {
        JLabel espacio = new MarcoSvg(acento);
        espacio.setHorizontalAlignment(SwingConstants.CENTER);
        Dimension tamano = new Dimension(210, 148);
        espacio.setPreferredSize(tamano);
        espacio.setMinimumSize(tamano);
        espacio.setMaximumSize(tamano);
        espacio.setBackground(FONDO);
        espacio.getAccessibleContext().setAccessibleName("Retrato SVG: " + personaje);
        espacio.setToolTipText("Retrato SVG del " + personaje);
        
        return espacio;
    }

    private JPanel crearPanelSalud(JProgressBar barra, JLabel vida) {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setOpaque(false);
        JPanel rotulo = new JPanel(new BorderLayout());
        rotulo.setOpaque(false);
        rotulo.add(crearEtiquetaCategoria("VIDA", TEXTO_SECUNDARIO), BorderLayout.WEST);
        rotulo.add(vida, BorderLayout.EAST);
        panel.add(rotulo, BorderLayout.NORTH);
        panel.add(barra, BorderLayout.SOUTH);
        return panel;
    }

    private JProgressBar crearBarraVida(Color color) {
        JProgressBar barra = new JProgressBar(0, 100);
        barra.setStringPainted(false);
        barra.setForeground(color);
        barra.setBackground(SUPERFICIE);
        barra.setBorderPainted(true);
        barra.setBorder(new LineBorder(new Color(59, 74, 73), 1, false));
        barra.setPreferredSize(new Dimension(120, 14));
        return barra;
    }

    private JButton crearBoton(String texto, Color color, Color colorTexto,
            Dimension tamano, ActionListener accion) {
        Color borde = "ATACAR".equals(texto) ? color : TEXTO_SECUNDARIO;
        JButton boton = new BotonCortado(texto, color, borde);
        boton.addActionListener(accion);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setBackground(color);
        boton.setForeground(colorTexto);
        boton.setFont(new Font(Font.SANS_SERIF, Font.BOLD | Font.ITALIC,
                "ATACAR".equals(texto) ? 14 : 12));
        boton.setPreferredSize(tamano);
        boton.setBorder(BorderFactory.createEmptyBorder(8, 11, 8, 11));
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(false);
        return boton;
    }

    private void ejecutarAccion(TipoAtaque tipo) {
        actualizarInterfaz(juego.atacar(tipo));
        actualizarBotones();
    }

    private void actualizarInterfaz(String mensaje) {
        User user = juego.getUser();
        Enemigo enemigo = juego.getEnemigo();

        lblNombreUsuario.setText(user.getNombre());
        lblAtaqueUsuario.setText(String.format("%-12s %d", "ATAQUE", user.getAtaque()));
        lblDefensaUsuario.setText(String.format("%-12s %d", "DEFENSA", user.getDefensa()));
        lblNivelUsuario.setText(String.format("%-12s %d", "NIVEL", user.getNivel()));
        lblExperienciaUsuario.setText(String.format("%-12s %d", "EXP.", user.getExperiencia()));
        actualizarSalud(barraVidaUsuario, lblVidaUsuario, user.getVitalidad(), user.getVidaMaxima());
        actualizarPociones(lblPocionesUsuario, user.getCantidadPocion());

        lblNombreEnemigo.setText(enemigo.getNombre());
        lblAtaqueEnemigo.setText(String.format("%-12s %d", "ATAQUE", enemigo.getAtaque()));
        lblDefensaEnemigo.setText(String.format("%-12s %d", "DEFENSA", enemigo.getDefensa()));
        actualizarSalud(barraVidaEnemigo, lblVidaEnemigo,
                enemigo.getVitalidad(), enemigo.getVidaMaxima());

        lblNumeroEnemigo.setText(String.format("CONTACTO %02d / 10", juego.getNumeroEnemigo()));
        lblEstado.setText(resumirMensaje(mensaje));
    }

    private void actualizarPociones(JLabel etiqueta, int cantidad) {
        if (cantidad <= 0) {
            etiqueta.setText("");
            etiqueta.setIcon(null);
            return;
        }
        int iconSize = 18; 
        int gap = 4;       
        
        int totalWidth = (iconSize * cantidad) + (gap * (cantidad - 1));
        int totalHeight = iconSize;
        BufferedImage combinedImage = new BufferedImage(totalWidth, totalHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = combinedImage.createGraphics();

        int x = 0;
        for (int i = 0; i < cantidad; i++) {
            ImageIcon icon = IconPNG.getIcon(TipoIcon.POCIONES, iconSize, totalHeight, false);
            if (icon != null) {
                g2d.drawImage(icon.getImage(), x, 0, null);
            }
            x += iconSize + gap;
        }
        g2d.dispose();
        etiqueta.setText("");
        etiqueta.setIcon(new ImageIcon(combinedImage));
    }

    private void actualizarSalud(JProgressBar barra, JLabel etiqueta, int actual, int maxima) {
        int porcentaje = maxima == 0 ? 0 : (int) ((long) actual * 100 / maxima);
        barra.setValue(porcentaje);
        etiqueta.setText(String.format("%d / %d", actual, maxima));
    }

    private String resumirMensaje(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            return " ";
        }
        String resumen = mensaje.replaceAll("\\s+", " ").trim();
        if (resumen.length() > 120) {
            return resumen.substring(0, 117) + "...";
        }
        return resumen;
    }

    private void actualizarBotones() {
        boolean partidaActiva = !juego.estaTerminado();
        btnAtacar.setEnabled(partidaActiva);
        btnDefenderse.setEnabled(partidaActiva);
        btnUsarArco.setEnabled(partidaActiva);
        btnUsarPocion.setEnabled(partidaActiva && juego.getUser().tienePociones());
    }

    private static Path2D crearFormaCortada(int ancho, int alto, int corte, boolean espejo) {
        Path2D forma = new Path2D.Float();
        if (espejo) {
            forma.moveTo(corte, 0);
            forma.lineTo(ancho - 1, 0);
            forma.lineTo(ancho - 1, alto - corte);
            forma.lineTo(ancho - corte, alto - 1);
            forma.lineTo(0, alto - 1);
            forma.lineTo(0, corte);
        } else {
            forma.moveTo(0, 0);
            forma.lineTo(ancho - corte, 0);
            forma.lineTo(ancho - 1, corte);
            forma.lineTo(ancho - 1, alto - 1);
            forma.lineTo(corte, alto - 1);
            forma.lineTo(0, alto - corte);
        }
        forma.closePath();
        return forma;
    }

    private static class PanelCortado extends JPanel {
        private final Color acento;
        private final boolean espejo;

        PanelCortado(LayoutManager layout, Color acento, boolean espejo) {
            super(layout);
            this.acento = acento;
            this.espejo = espejo;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            Shape forma = crearFormaCortada(getWidth(), getHeight(), 20, espejo);
            g.setColor(getBackground());
            g.fill(forma);
            g.setColor(acento);
            g.setStroke(new BasicStroke(1.4f));
            g.draw(forma);
            g.dispose();
        }
    }

    private static class MarcoSvg extends JLabel {
        private final Color acento;

        MarcoSvg(Color acento) {
            this.acento = acento;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            Shape forma = crearFormaCortada(getWidth(), getHeight(), 16, false);
            g.clip(forma);
            g.setColor(getBackground());
            g.fillRect(0, 0, getWidth(), getHeight());
            super.paintComponent(g);
            g.setClip(null);
            g.setColor(acento);
            g.setStroke(new BasicStroke(1.4f));
            g.draw(forma);
            g.dispose();
        }
    }

    private static class BotonCortado extends JButton {
        private final Color borde;

        BotonCortado(String texto, Color fondo, Color borde) {
            super(texto);
            this.borde = borde;
            setBackground(fondo);
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            Shape forma = crearFormaCortada(getWidth(), getHeight(), 12, false);
            Color fondo = isEnabled() ? getBackground() : new Color(65, 63, 64);
            if (getModel().isPressed()) {
                fondo = fondo.darker();
            } else if (getModel().isRollover()) {
                fondo = fondo.brighter();
            }
            g.setColor(fondo);
            g.fill(forma);
            g.setColor(borde);
            g.setStroke(new BasicStroke(1.2f));
            g.draw(forma);
            g.dispose();
            super.paintComponent(graphics);
        }
    }
}
