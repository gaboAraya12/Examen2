/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemarifas;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class SistemaRifas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Rifa rifas = new Rifa();
        int opciones = 0;
        do{
            opciones = Integer.parseInt(JOptionPane.showInputDialog("=== opciones ===\n"
                    + "1. venta manual \n"
                    + "2. Gallo Tapado \n"
                    + "3. Visualización \n"
                    + "4. Cosulta por comprados \n"
                    + "5. Estadisticas y Recaudación\n"
                    + "6. Sorteo Complejo\n"
                    + "7. Salir\n"
                    + "Escriba el número de la opción: "));
            switch (opciones){
                case 1:
                    rifas.ventaManual();
                    break;
                case 2:
                    rifas.galloTapado();
                    break;
                case 3:
                    rifas.verTalonario();
                    break;
                case 4:
                    rifas.consultarComprador();
                    break;
                case 5:
                    rifas.EstadisticasRecaudacion();
                    break;
                case 6:
                    rifas.sorteoComplejo();
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null, "saliendo del sistema...");
                    break;
            }
        }while (opciones != 7);
        
        
    }
    
    
}
