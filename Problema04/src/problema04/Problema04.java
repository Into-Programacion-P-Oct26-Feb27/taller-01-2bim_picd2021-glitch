/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class Problema04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        boolean ciclo = true;
        String name;
        String cadena = "";
        String teclado;
        double saldo;
        double auxiliar;
        
        int contadorR = 0;
        int contadorD = 0;
        int contadorS = 0;
        
        double tD=0;
        double tR=0;

        System.out.println("Ingrese su nombre");
        name = entrada.nextLine();
        cadena = String.format("Cliente: %s", name);

        System.out.println("Ingrese su saldo inicial");
        saldo = entrada.nextDouble();
        cadena = String.format("%s\nSaldo inicial: %.2f\n", cadena, saldo);
        cadena = String.format("%s\nResumen de operaciones:\n",cadena);

        do {
            System.out.println("OPERACIONES BANCARIAS\n"
                    + "\n"
                    + "1. Consultar saldo\n"
                    + "2. Depositar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Finalizar operaciones\n"
                    + "\n"
                    + "Seleccione una opción:");

            int opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.printf("Su saldo es: %.2f\n", saldo);
                    contadorS= contadorS+1;

                    break;
                case 2:
                    System.out.println("Ingrese el valor a depositar");
                    auxiliar = entrada.nextDouble();
                    if(auxiliar >0){
                        saldo = saldo+auxiliar;
                        contadorD= contadorD+1;
                        tD= tD+auxiliar;
                    }else {
                        System.out.println("No se puede depositar "
                                + "valores menores a 0");
                    }

                    break;
                case 3:
                    System.out.println("Ingrese el valor a retirar");
                    auxiliar = entrada.nextDouble();
                    if (auxiliar<saldo){
                        saldo = saldo-auxiliar;
                        tR=tR+auxiliar;
                        contadorR=contadorR+1;
                    }else {
                        System.out.println("No se puede retirar un valor"
                                + " mayor al saldo");
                    }

                    break;
                case 4:
                    ciclo = false;
                    break;
                default:
                    ciclo = true;
            }

        } while (ciclo);
        
        System.out.printf("%sNúmero de consultas de saldo: %d\n" +
            "Número de depósitos: %d\n" +
            "Número de retiros: %d\n" +
            "Total depositado: $%.2f\n" +
            "Total retirado: $%.2f\n" +
            "Saldo final: $%.2f",cadena,contadorS,contadorD,contadorR,tD,tR,saldo);

    }

}
