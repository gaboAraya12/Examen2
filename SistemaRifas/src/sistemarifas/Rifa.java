/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemarifas;

import java.util.Random;
import javax.swing.JOptionPane;


/**
 *
 * @author Laboratorio
 */
public class Rifa {
    int numeros = 100;
    private int[] rifa = new int[numeros];  
    Random random = new Random();
    
    private String nombres = "";
    private String tel = "";


    public Rifa() {
        for (int i = 0; i < rifa.length; i++) {
            rifa[i] = i + 1;
        } 
    }
    
    
    

    public int[] getRifa() {
        return rifa;
    }

    public void setRifa(int[] rifa) {
        this.rifa = rifa;
    }

    public int getNumeros() {
        return numeros;
    }

    public void setNumeros(int numeros) {
        this.numeros = numeros;
    }
    

    
    
    public void ventaManual(){
        int numeros = Integer.parseInt(JOptionPane.showInputDialog("Escriba el número que desee comprar: "));
        for (int i = 0; i < rifa.length; i++) {
            rifa[i] = numeros;
            
            
        }
        String nomClien = JOptionPane.showInputDialog("Escriba su nombre: ");
        int numClient = Integer.parseInt(JOptionPane.showInputDialog("Escriba su numero de telefono: "));
        
    }
    
    public void galloTapado(){
        int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuántos números desea obtener: "));
        for (int i = 0; i < cantidad; i++) {
            rifa[i] = random.nextInt(0,100);
        }
        String nomClien = JOptionPane.showInputDialog("Escriba su nombre: ");
        int numClient = Integer.parseInt(JOptionPane.showInputDialog("Escriba su numero de telefono: "));        
        JOptionPane.showMessageDialog(null, "Sus números se han guardado correctamente");
    }
    
    public void verTalonario(){
        String tabla = "";
        for (int i = 0; i < rifa.length; i++) {
            tabla += "[" + rifa[i] + "]";
        }
   
        JOptionPane.showMessageDialog(null, tabla);
                
    }
    
    public void consultarComprador(){
        
    }
    
    public void EstadisticasRecaudacion(){
        
    }
    
    public void sorteoComplejo(){
        
    }

        
}
    

