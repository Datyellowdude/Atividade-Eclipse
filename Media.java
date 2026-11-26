package media;

import java.util.Scanner;

public class Media {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		        Scanner scanner = new Scanner(System.in);

		        System.out.print("Digite a nota 1: ");
		        double nota1 = scanner.nextDouble();

		        System.out.print("Digite a nota 2: ");
		        double nota2 = scanner.nextDouble();

		        System.out.print("Digite a nota 3: ");
		        double nota3 = scanner.nextDouble();

		        double media = (nota1 + nota2 + nota3) / 3.0;

		        System.out.printf("Média: %.2f%n", media);

		        if (media >= 7.0) {
		            System.out.println("Situação: Aprovado");
		        } else if (media >= 5.0) {
		            System.out.println("Situação: Recuperação");
		        } else {
		            System.out.println("Situação: Reprovado");
		        }

		        scanner.close();
		    }
		
	

}
