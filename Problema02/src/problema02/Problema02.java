/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;

/**
 *
 * @author SALASC
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        double c;
        double f=20;
        
        for(int i=0; i<=20; i++){
            c =5*(f-32)/9;
            System.out.printf("Operacion(%d) Fahrenheit: %.2f ===> Celcius: %.2f\n", i,f,c);
        f=f+4;
            
        }
        
        
    }
    
}
