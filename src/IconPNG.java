import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;

enum TipoIcon {
    USER, ENEMIGO, ENEMIGO_FINAL, POCIONES
}

public class IconPNG {
    private static final int PAD_Y = 30;
    private static final int PAD_X = 28;

    public static ImageIcon getIcon(TipoIcon tipo, int width, int height) {
        return IconPNG.getIcon(tipo, width, height, true);
    }

    public static ImageIcon getIcon(TipoIcon tipo, int width, int height, boolean padding) {
        Path iconPath = switch (tipo) {
            case USER -> Path.of("icons", "user.png");
            case ENEMIGO -> Path.of("icons", "enemigo.png");
            case ENEMIGO_FINAL -> Path.of("icons", "enemigo_final.png");
            case POCIONES -> Path.of("icons", "pociones.png");
        };

        int finalWidth = width;
        int finalHeight = height;

        if (padding) {
            finalWidth = width - PAD_X;
            finalHeight = height - PAD_Y;
        }

        

        try {
            URL url = iconPath.toUri().toURL();
            BufferedImage originalImage = ImageIO.read(url);
            if (originalImage == null) {
                return null;
            }

            //Pomenyat na aules
            BufferedImage resizedImage = new BufferedImage(finalWidth, finalHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = resizedImage.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2d.drawImage(originalImage, 0, 0, finalWidth, finalHeight, null);
            g2d.dispose();

            
            return new ImageIcon(resizedImage);
            
        } catch (IOException e) {
            return null;
        }
    }
}