import java.awt.image.BufferedImage;
import java.util.concurrent.RecursiveAction;
//Clase abstracta común a todos
abstract public class ProcesadorImagenes extends RecursiveAction{
    
    protected static final int UMBRAL = 100; 
    static BufferedImage imagenRGB;
    public static final Filtro[] filtros=new Filtro[2];

    public static void iniciarFiltros() throws Exception{
        filtros[0] = new EscalaGrises();
        filtros[1] = new Invertir();
    }
    
    //metodo que reescribiran las subclases
    public abstract void compute();
}
