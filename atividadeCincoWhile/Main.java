/* Atividade 5
• Vamos fazer um programa em que você pedirá para o usuário digitar
um número;
• O programa só deve terminar quando o usuário digitar zero;
• Quando ele digitar imprima:
• Quantos números que foram digitados;
• Quantos são pares;
• Quantos são ímpares;
• E a média dos valores digitados; */


package jenifer.atividadecinco;

import java.util.Scanner;

public class AtividadeCinco {

    public static void main(String[] args) {
        Scanner entrada = new Scanner( System.in);
  
        int numero, contador, par, soma;
        double media;
        
        System.out.println("Digite um numero: ");
        numero = entrada.nextInt();
        
        while ( numero != 0){
            contador++;
            if( numero % 2 == 0 ){
                par++;}
            soma += numero;
            
        System.out.println("Digite um numero: ");
        numero = entrada.nextInt();    
        }
        if ( contador == 0)
            System.out.println("\nNao houve leitura de valores valida");
        else{
            System.out.println("numeros digitados: " + contador);
            System.out.println("Pares " + par );
            System.out.println("Impares " + ( contador - par));
            System.out.println("Media " + ((double)(soma)/ contador ));
        }
        
      
    }
}