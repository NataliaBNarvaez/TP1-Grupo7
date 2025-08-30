import java.awt.Color;

public class EscalaGrises extends Filtro{
 
    @Override
    public Color calcularColor(Color pixel) {
        int gris = (int) (0.299 * pixel.getRed() + 0.587 * pixel.getGreen() + 0.114 * pixel.getBlue());
        Color grisColor = new Color(gris, gris, gris);
        return grisColor;
    }
}
