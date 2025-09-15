/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jeniferdias;

import java.util.Scanner;

/**
 *
 * @author nunes
 */
public class Jeniferdias {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o dia do seu nascimento: ");
        int dia = scanner.nextInt();

        System.out.print("Digite o mes do seu nascimento: ");
        int mes = scanner.nextInt();

        System.out.print("Digite o ano do seu nascimento: ");
        int anoNasc = scanner.nextInt();
        
        System.out.print("Digite o dia atual: ");
        int diaAtual = scanner.nextInt();
        System.out.print("Digite o mes atual: ");
        int mesAtual = scanner.nextInt();
        System.out.print("Digite o ano atual: ");
        int anoAtual = scanner.nextInt();
        
        int totalAnos;
        totalAnos = 360 * ((anoAtual - 1)-anoNasc);
        
        int totalMeses;
        if (mesAtual >= mes) {
            totalMeses = mesAtual - mes;
        } else {
            totalMeses = (mesAtual + 12) - mes;
            totalAnos -= 1;
        }

        int diasCalc;
        if (diaAtual >= dia) {
            diasCalc = diaAtual - dia;
        } else {
            diasCalc = (diaAtual + 30) - dia;
            totalMeses -= 1;
            if (totalMeses < 0) {
                totalMeses += 12;
                totalAnos -= 1;
            }
        }

        int totalDias = totalAnos + (totalMeses * 30) + diasCalc;

        System.out.println("\n" + nome + ", você já viveu aproximadamente " + totalDias + " dias.");
    }
}
