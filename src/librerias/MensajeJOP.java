package librerias;

import javax.swing.JOptionPane;

/**
 *
 * @author alanG
 */
public class MensajeJOP
{
    public void MensajeInformacion(String texto)
    {
        JOptionPane.showMessageDialog(null, texto, "Informacion", JOptionPane.INFORMATION_MESSAGE);
    }
    public void MensajeAdvertencia(String texto)
    {
        JOptionPane.showMessageDialog(null, texto, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
    public void MensajeError(String texto)
    {
        JOptionPane.showMessageDialog(null, texto, "Error", JOptionPane.ERROR_MESSAGE);
    }
    public void MensajePregunta(String texto)
    {
        JOptionPane.showMessageDialog(null, texto, "Pregunta", JOptionPane.QUESTION_MESSAGE);
    }
}
