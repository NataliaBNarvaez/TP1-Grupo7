import java.awt.Color;

public class Invertir extends Filtro{
    //
   @Override
   public Color calcularColor(Color pixel) {
       int rgb = pixel.getRGB();
       int r = 255 - ((rgb >> 16) & 0xFF);
       int g = 255 - ((rgb >> 8) & 0xFF);
       int b = 255 - (rgb & 0xFF);
       int nuevoRGB = (r << 16) | (g << 8) | b;
       Color color= new Color(nuevoRGB);

       return color;
   }
    
}
