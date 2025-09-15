import java.util.Scanner;

public class DiasVividos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o dia do seu nascimento: ");
        int diaNascimento = scanner.nextInt();

        System.out.print("Digite o mês do seu nascimento (1 a 12): ");
        int mesNascimento = scanner.nextInt();

        System.out.print("Digite o ano do seu nascimento: ");
        int anoNascimento = scanner.nextInt();

        // Data atual fixa: 19/08/2025
        int diaAtual = 19;
        int mesAtual = 8;
        int anoAtual = 2025;

        // Cálculo dos dias vividos
        int anosVividos = anoAtual - anoNascimento;
        int mesesVividos = mesAtual - mesNascimento;
        int diasVividos = diaAtual - diaNascimento;

        // Ajuste se os dias ou meses forem negativos
        if (diasVividos < 0) {
            diasVividos += 30;
            mesesVividos -= 1;
        }

        if (mesesVividos < 0) {
            mesesVividos += 12;
            anosVividos -= 1;
        }

        int totalDias = (anosVividos * 360) + (mesesVividos * 30) + diasVividos;

        // Saída
        System.out.println("\nOlá " + nome + ", você já viveu aproximadamente " + totalDias + " dias.");
    }
}

