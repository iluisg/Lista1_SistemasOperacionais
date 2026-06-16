package controller;

public class OperacoesController {

	public OperacoesController() {
		super();
	}
	
	public void medirTempoVetor(int tamanho) {
		int[] vetor = new int[tamanho];
        
        // Preencher o vetor com 0 (conforme solicitado)
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = 0;
        }

        // Medir o tempo de percorrer o vetor
        double tempoInicial = System.nanoTime();    
        double tempoFinal = System.nanoTime();
        double tempoTotal = (tempoFinal - tempoInicial) / Math.pow(10, 9);
        
        System.out.println("Vetor de " + tamanho + " posições: " + tempoTotal + "s.");
	}
	
	//Recebe uma frase, divide em palavras, imprime cada palavra
	public void divideFrases(String frase) {
		String[] vetorPalavras = frase.split(";");
			
		System.out.println("Texto inserido: " + frase);
        System.out.println("Quantidade de partes: " + vetorPalavras.length);
       
	}
	
	public void analisaVetor(int[] vetor) {
        System.out.println("--- Resultado da Análise ---");
        
        // Uso do for each conforme solicitado
        for (int i : vetor) {
            // Verifica se é ímpar
            if (i % 2 != 0) {
                System.out.println(i + " é ímpar.");
            } 
            // Se for par, verifica se é múltiplo de 10
            else if (i % 10 == 0) {
                System.out.println(i + " é par e múltiplo de 10.");
            }
        }
	}
	
}
