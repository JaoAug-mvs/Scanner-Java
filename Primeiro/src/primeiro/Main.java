/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package primeiro;

import java.util.Scanner;

/**
 *
 * @author 32614169
 */


public class Main {
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){ 
        Scanner entrada = new Scanner (System.in);
        
        int a, b, soma, sub;
        double x, y, multi, divis;
        String nome;
        System.out.println("Por faver me diga o seu nome: ");
        nome = entrada.nextLine();
        System.out.println("Ola " + nome);
        System.out.println("Digite dois numeros: ");
        a = entrada.nextInt();
        b = entrada.nextInt();
        
        soma = a+b ;
        sub = a-b ;
        
        System.out.println("Resultado Soma: " + a + " + " + b + " = " + soma);
        System.out.println("Resultado Subtracao: " + a + " - " + b + " = " + sub);
        
        System.out.println("Digite outros dois numeros: ");
        x = entrada.nextInt();
        y = entrada.nextInt();
        
        multi = x*y ;
        divis = x/y ;
        
        System.out.println("Resultado Multiplicacao: " + x + " x " + y + " = " + multi);
        System.out.println("Resultado Divisao: " + x + " / " + y + " = " + divis);
        // TODO code application logic here
    }
    
}
