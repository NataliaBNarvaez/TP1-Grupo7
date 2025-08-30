import java.awt.Color;
import java.awt.image.BufferedImage;
public class CambiarColorTotal extends ProcesadorImagenes {
private int inicioY;
private int finY;
private BufferedImage imagenRGB;

    public CambiarColorTotal(int ini, int fin, BufferedImage imagen)  {
            this.imagenRGB=imagen;
            this.inicioY = ini;
            this.finY = fin;
            try {
                iniciarFiltros();
            } catch (Exception e) {
            }
    }

    @Override
    public void compute() {
        //Como modifica la imagen en su totalidad, toma el inicio y final real de la imagen
        if (finY - inicioY <= UMBRAL) {
            // Procesamiento de los colores de cada pixel de la imagen
            for (int y = inicioY; y < finY; y++) {
                for (int x = 0; x < imagenRGB.getWidth(); x++) {
                    Color pixel = new Color(imagenRGB.getRGB(x, y));
                    Color colorResultado = filtros[0].calcularColor(pixel);
                    imagenRGB.setRGB(x, y, colorResultado.getRGB());
                }
            }
        } else {
            // Dividir en dos tareas
            int medioY = (inicioY + finY) / 2;
            CambiarColorTotal parte1 = new CambiarColorTotal(inicioY, medioY,imagenRGB);
            CambiarColorTotal parte2 = new CambiarColorTotal(medioY, finY,imagenRGB);
            invokeAll(parte1, parte2);
        }
    }

    public BufferedImage imagenNueva(){
        return imagenRGB;
    }
}
