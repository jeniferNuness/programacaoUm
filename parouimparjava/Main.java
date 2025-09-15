/* Atividade 4
Jogo de Par ou Ímpar
Desenvolva um programa em Java que simule um jogo de Par ou Ímpar entre o
usuário e o computador. O programa deve seguir as seguintes regras:
• Solicitar ao usuário que escolha entre Par (P) ou Ímpar (I).
• Pedir ao usuário que insira um número inteiro entre 0 e 10.
• O programa deve gerar aleatoriamente um número inteiro entre 0 e 10 para representar a
jogada do computador.
• Somar os dois números e determine se o resultado é par ou ímpar.
• Comparar o resultado com a escolha inicial do usuário e exibir:
• O número digitado pelo usuário
• O número gerado pelo computador
• O resultado da soma
• A mensagem Venceu! se o usuário acertou ou Perdeu! se errou. */


package jenifer.atividadequatro;

import java.util.Random;
import java.util.Scanner;


public class Atividadequatro {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner( System.in);
        Random aleatorio = new Random();
        
        int soma, numEscolhido, numAleatorio;
        char alternEscolhida;
        
        System.out.println("Escolha entre P ou I: ");
        alternEscolhida = entrada.next().toUpperCase().charAt(0);
        System.out.println("Escolha um numero de 0 a 10: ");
        numEscolhido = entrada.nextInt();
        
        numAleatorio = aleatorio.nextInt( 10 ) + 1;
        System.out.println("Numero escolhido pelo computador: " + numAleatorio);
          
        soma = numEscolhido + numAleatorio;
       
        if (soma % 2 == 0)
        {
            if ( alternEscolhida == 'P'){
                System.out.println("Venceu! ");
            }
         else {
            System.out.println("Perdeu! ");
        }
        }
        else
        {
        if (alternEscolhida == 'I'){
        System.out.println("Venceu! ");
        } 
        else {
            System.out.println("Perdeu! ");
        }
        }

    }        
}    