import java.awt.Color;
import java.awt.image.BufferedImage;

public class CambiarMitad extends ProcesadorImagenes {
    private int inicioY;
    private int finY;
    private BufferedImage imagenRGB;

    public CambiarMitad(int ini, int fin, BufferedImage imagen) {
        this.imagenRGB = imagen;
        this.inicioY = ini;
        this.finY = fin/2;
        try {
            iniciarFiltros();
        } catch (Exception e) {
        }
    }

    @Override
    public void compute() {
        if (finY - inicioY <= UMBRAL) {
            // Procesamiento de los colores de cada pixel de la imagen
            for (int y = inicioY; y < finY; y++) {
                for (int x = 0; x < imagenRGB.getWidth(); x++) {
                    Color pixel = new Color(imagenRGB.getRGB(x, y));
                    Color colorResultado = filtros[1].calcularColor(pixel);
                    imagenRGB.setRGB(x, y, colorResultado.getRGB());
                }
            }
        } else {
            // Dividir en dos tareas
            int medioY = (inicioY + finY) / 2;
            CambiarMitad parte1 = new CambiarMitad(inicioY, medioY*2, imagenRGB);
            CambiarMitad parte2 = new CambiarMitad(medioY, finY*2, imagenRGB);
            invokeAll(parte1, parte2);
        }
    }

    public BufferedImage imagenNueva() {
        return imagenRGB;
    }
}