/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

/**
 *
 * @author SALASC
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int a;
        int b;
        int c;
        int d;
        int sumA=0;
        int sumB=0;
        int sumC=0;
        int sumD=0;
        
        for(int i=0; i<=20; i++){
            //30-i 60-i*2 90-i*3 120-i*4
            a=30-i;
            b=60-i*2;
            c=90-i*3;
            d=120-i*4;
            System.out.printf("%d-%d-%d-%d\n",a,b,c,d);
            sumA = sumA+a;
            sumB = sumB+b;
            sumC= sumC+c;
            sumD= sumD+d;
                    
        
        }
        System.out.printf("Totales= %d-%d-%d-%d", sumA,sumB,sumC,sumD);
        
    }
    
}
