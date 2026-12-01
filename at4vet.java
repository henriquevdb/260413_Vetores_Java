package vetor;

import java.util.Arrays;
import java.util.Scanner;

public class at4vet {
	
	public static void main(String[] args) { 

	Scanner teclado = new Scanner(System.in);
	int vet[] = new int[10];
	int par[] = new int[10];
	int impar[] = new int[10];
	
	int i;
	
	for(i=0;i<vet.length;i++) {
		System.out.print("Digite seu número vet["+ i +"]:");
		vet[i]=teclado.nextInt();
		if(vet[i]%2==0) {
			par[i] = vet[i];
		}
		else {
			impar[i] = vet[i];
		}
	}
	
	System.out.println("\nValores normais: \n");
	
	for(i=0;i<vet.length;i++) {
		System.out.print("O vet["+ i +"] vale:" + vet[i] + "\n");
	}
	
	System.out.println("\nValores pares: \n");
	
	for(i=0;i<vet.length;i++) {
		if(vet[i]%2==0) {
		System.out.print("O par["+ i +"] vale:" + par[i] + "\n");
		}
	}
	
	System.out.println("\nValores impares: \n");
	
	for(i=0;i<vet.length;i++) {
		if(vet[i]%2!=0) {
		System.out.print("O vet["+ i +"] vale:" + impar[i] + "\n");
		}
	}
	
	}
}


