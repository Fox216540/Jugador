import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URI;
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
        String iconPath;
        switch (tipo) {
            case USER:
                iconPath = "/icons/usuario.png";
                break;
            case ENEMIGO:
                iconPath = "/icons/enemigo.png";
                break;
            case ENEMIGO_FINAL:
                iconPath = "/icons/enemigo_final.png";
                break;
            case POCIONES:
                iconPath = "/icons/pociones.png";
                break;
            case null:
                iconPath = "";
                break;
        }


        int finalWidth = width;
        int finalHeight = height;

        if (padding) {
            finalWidth = width - PAD_X;
            finalHeight = height - PAD_Y;
        }

        

        ImageIcon imagen=new ImageIcon(iconPath); 
        new ImageIcon(imagen.getImage().getScaledInstance(finalWidth, finalHeight, Image.SCALE_DEFAULT));
            
        return new ImageIcon(imagen.getImage().getScaledInstance(finalWidth, finalHeight, Image.SCALE_DEFAULT));
    }
}