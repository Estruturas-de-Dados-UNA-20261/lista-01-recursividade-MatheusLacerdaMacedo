package exercicios;

import java.util.Scanner;

public class SequenciaInversa {

    public static void imprimirInverso(int n, Scanner sc) {
        if (n == 0) {
            return;
        }

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        imprimirInverso(n - 1, sc);

        System.out.print(numero + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números você deseja digitar? ");
        int n = sc.nextInt();

        System.out.println("Digite os números:");

        
        imprimirInverso(n, sc);

        sc.close();
    }
}