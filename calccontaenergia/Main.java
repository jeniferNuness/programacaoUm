/*
Energia Elétrica
Crie um algoritmo que calcule o valor da conta de energia elétrica de um cliente,
considerando o consumo em kWh e aplicando as seguintes regras:
• Cada kWh custa R$ 0,50.
• Se o consumo for maior que 200 kWh, aplicar um acréscimo de 20% sobre o valor total.
• Se o consumo for menor que 50 kWh, aplicar um desconto de 10% sobre o valor total.
• Caso contrário, cobrar apenas o valor normal (sem desconto ou acréscimo).
O algoritmo ler o consumo do cliente e deve exibir o consumo informado e o valor
final da conta de luz.
*/

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o consumo em kWh: ");
        double consumo = scanner.nextDouble();
        
        double precoKWh = 0.50;
        double valor = consumo * precoKWh;
        
        if (consumo > 200) {
            valor = valor * 1.20;
        } else if (consumo < 50) {
            valor = valor * 0.90;
        }

        System.out.println("\n--- Conta de Energia ---");
        System.out.println("Consumo informado: " + consumo + " kWh");
        System.out.printf("Valor final da conta: R$ %.2f%n", valor);

        scanner.close();
    }
}
