/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package menu9;
/**
 * @author juanse
 * fecha: viernes 05 de septiembre de 2025
 * Requerimientos: Mostrar un menu de opciones y ejecutar la acción según la opción seleccionada por el usuario
 */
import javax.swing.JOptionPane;
public class Menu9 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // ENTRADAS PROCESOS Y SALIDAS
        String menu = "     MENU \n    " + 
            "1. clasificar su calificación \n" + 
            "2. clasificar su edad \n" + 
            "3. Salida \n" + 
            "Escriba el número: ";
        int opcion =Integer.parseInt(JOptionPane.showInputDialog(menu));
        switch(opcion){
            case 1:
                int nota = Integer.parseInt(JOptionPane.showInputDialog("Ingrese una nota de 0 a 100"));
                if (nota>=0 && nota<=100) {
                    if (nota>=90){
                        JOptionPane.showMessageDialog(null, "El estudiante tiene un desempeño excelente");
                    } else if (nota>=60) {
                        JOptionPane.showMessageDialog(null, "El estudiante aprueba");
                    } else {
                        JOptionPane.showMessageDialog(null, "El estudiante reprueba");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "La nota no es valida");
                }
                break;
            case 2:
                int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad de la persona"));
                if (edad>=60) {
                    JOptionPane.showMessageDialog(null, "La persona se clasifica como adulto mayor.");
                } else if (edad>=18){
                    JOptionPane.showMessageDialog(null, "La persona se clasifica como adulto.");
                } else if (edad>=10) {
                    JOptionPane.showMessageDialog(null, "La persona se clasifica como adolescente.");
                } else {
                    JOptionPane.showMessageDialog(null, "La persona se clasifica como niño");
                }
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Fin del programa");
                break;
        }
    }
}
