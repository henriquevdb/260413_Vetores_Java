package vetor;

import java.util.Arrays;
import java.util.Scanner;

public class at2vet {
	
	public static void main(String[] args) { 

	Scanner teclado = new Scanner(System.in);
	int vet[] = new int[10];
	
	int i;

	for(i=0;i<vet.length;i++) {
		System.out.print("Digite seu número vet["+ i +"]:");
		vet[i]=teclado.nextInt();
	}
	for(i=0;i<vet.length;i++) {
		System.out.print("O vet["+ i +"] vale:" + vet[i] + "\n");
	}
	}
}
