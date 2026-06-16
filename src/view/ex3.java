//3. Fazer uma aplicação Java em Eclipse, que permita ao usuário, por Scanner ou JOptionPane,
//entrar o tamanho (n) de um vetor de inteiros (limite a entrada a 100) e entrar com os n
//valores. Deve-se fazer uma classe de controle que tenha uma operação que receba o vetor
//como parâmetro, percorra o vetor utilizando for each e, caso o número seja ímpar, exiba o
//número e a indicação que é ímpar e, caso seja par, exiba apenas os múltiplos de 10, e a
//indicação de que são pares e múltiplos de 10. A resposta deve ser um print do console com
//um vetor de entrada de 8 posições.

package view;

import javax.swing.JOptionPane;
import controller.OperacoesController;

public class ex3 {

	public static void main(String[] args) {

		OperacoesController op = new OperacoesController();

		int n = Integer.MIN_VALUE;

		// Loop para garantir que o tamanho n seja válido (até 100)
		while (n <= 0 || n > 100) {
			n = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho do vetor (máximo 100):"));
			if (n > 100) {
				JOptionPane.showMessageDialog(null, "Tamanho inválido! O limite é 100.");
			}
		}

		int[] vetor = new int[n];

		// Preenchimento do vetor
		for (int i = 0; i < n; i++) {
			vetor[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor para a posição " + i + ":"));
		}

		// Executa a operação de controle
		op.analisaVetor(vetor);
	}

}
