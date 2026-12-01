package vetor;

import java.util.Arrays;
import java.util.Scanner;

public class at3vet {
	
	public static void main(String[] args) { 

	int a;
	Scanner teclado = new Scanner(System.in);
	System.out.print("Qual o tamanho do seu vetor?");
	a = teclado.nextInt(); 
	int vet[] = new int[a];
	int i;
	
	System.out.println("O tamanho do seu vetor é " + a);

	for(i=0;i<vet.length;i++) {
		System.out.print("Digite seu número vet["+ i +"]:");
		vet[i]=teclado.nextInt();
	}
	for(i=0;i<vet.length;i++) {
		System.out.print("O vet["+ i +"] vale:" + vet[i] + "\n");
	}
	}
}
