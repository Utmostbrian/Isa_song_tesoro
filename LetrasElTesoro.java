import javax.swing.JOptionPane;

public class LetrasElTesoro {
    public static void main(String[] args) {
        // Array con todas las letras de la canción "El Tesoro"
        String[] letra = {
            "PASO TODO EL DÍA PENSANDO EN VOS",
            "AH-AH-AH, AH-AH",
            "VOS PENSÁS QUE PIERDO EL TIEMPO",
            "PERDÓN SI ESTOY DE NUEVO ACÁ",
            "PENSÉ QUE HABÍAS PREGUNTADO POR MÍ",
            "ME GUSTA ESTAR DE NUEVO ACÁ",
            "AUNQUE NO HAYAS PREGUNTADO POR MÍ",
            "VOY A QUEDARME UN POCO ACÁ",
            "CUIDARTE SIEMPRE A VOS EN LA DERROTA",
            "HASTA EL FINAL, EL FINAL"
        };
        
        // Mostrar cada línea en una ventana emergente
        for (int i = 0; i < letra.length; i++) {
            JOptionPane.showMessageDialog(
                null,                      
                letra[i],                       // Mensaje a mostrar
                "El Tesoro" , // Título de la ventana
                JOptionPane.INFORMATION_MESSAGE // Tipo de mensaje (icono de información)
            );
        }
        
 
    
    }
}