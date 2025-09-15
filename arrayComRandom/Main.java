package jenifer.atividadesete;

import java.util.Random;

public class AtividadeSete {

    public static void main(String[] args) {
        
        final int TAMANHO = 10;
        
        int[] vetor = new int[ TAMANHO ];
        
        System.out.println("\nGerando valores para vetor...");
        for(int i = 0; i < TAMANHO; i++)
            vetor[i] = new Random().nextInt(10);
        
        System.out.println("\n\nValores gerados: ");
        for( int i = 0; i < TAMANHO; i++ )
            System.out.println( vetor[i] + "  ");
    }
}