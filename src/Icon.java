enum TipoIcon {
    USER, ENEMIGO, ENEMIGO_FINAL
}

/**
 * IconData
 */
record IconData(String url, int width, int height){}

public class Icon {
    private static final int PAD_Y = 30;
    private static final int PAD_X = 28;

    public IconData getIcon(TipoIcon tipo, int width, int height) {
        URL url;
        switch (tipo) {
            case USER:
                url = getClass().getResource("/img/user.png");

                break;
            case ENEMIGO:
                break;
            case ENEMIGO_FINAL:
                break;
            default:
                break;
        }




        IconData data = new IconData("test", width - PAD_X, height - PAD_Y);
        return data;
    }
}
