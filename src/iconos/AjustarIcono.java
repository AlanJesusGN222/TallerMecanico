package iconos;

import javax.swing.*;
import java.awt.Image;

public class AjustarIcono
{

    public void PonerImagenLabel(JLabel label, String ruta, JFrame frame)
    {
        try
        {
            // Cargar la imagen original
            ImageIcon imagen = new ImageIcon(ruta);

            // Escalar la imagen al tamaño del JLabel
            ImageIcon icono = new ImageIcon(imagen.getImage().getScaledInstance(
                    label.getWidth(),
                    label.getHeight(),
                    Image.SCALE_DEFAULT)); // Usar SCALE_SMOOTH para mejor calidad

            // Establecer el icono en el JLabel
            label.setIcon(icono);
            frame.repaint();

        } catch (Exception e)
        {
            System.err.println("Error al cargar la imagen: " + e.getMessage());
            label.setIcon(null); // Limpiar el icono si hay error
        }
    }
}
