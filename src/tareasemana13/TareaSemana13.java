/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana13;

/**
 *
 * @author USER
 */
public class TareaSemana13 {

    /**
     */
    public static double calcularsalario(double horas, double pagohoras) {
      double salario = horas * pagohoras;
      return salario;  
    }
    public static void main (String[]args){
        double horas = 120;
        double pagohoras =5;
       double resultado = calcularsalario(horas, pagohoras);
       System.out.println("El salario semanal es:"+ resultado);
    }
}
