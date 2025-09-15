import java.awt.image.BufferedImage;
import java.io.File;
import java.util.concurrent.ForkJoinPool;
import javax.imageio.ImageIO;

public class main {
    public static void main(String[] args) throws Exception {

        File archivoEntrada = new File("C:\\Users\\natal\\OneDrive\\Escritorio\\patito.jpg");
        BufferedImage imagen = ImageIO.read(archivoEntrada);

        // Pasamos la imagen a formato RGB
        BufferedImage imagenRGB = new BufferedImage(imagen.getWidth(), imagen.getHeight(), BufferedImage.TYPE_INT_RGB);
        imagenRGB.getGraphics().drawImage(imagen, 0, 0, null);

        // Creamos una instancia del tipo de Procesador de Imagenes que querramos
        CambiarColorTotal prueba = new CambiarColorTotal(0, imagenRGB.getHeight(), imagenRGB);
        // CambiarMitad prueba = new CambiarMitad(0, imagenRGB.getHeight(), imagenRGB);

        /*
         * Creamos una instancia de un ForkJoinPool, que es un tipo especial
         * diseñado para ejecutar tareas paralelas usando múltiples hilos.
         */
        try (
                ForkJoinPool pool = new ForkJoinPool()) {
            pool.invoke(prueba);
        }

        // BufferedImage nueva = prueba.imagenNueva();

        File salida = new File("C:\\Users\\natal\\OneDrive\\Escritorio\\patitoNuevo.jpg");
        ImageIO.write(imagenRGB, "jpg", salida);

        System.out.println("La nueva imagen fue generada");

    }
}
