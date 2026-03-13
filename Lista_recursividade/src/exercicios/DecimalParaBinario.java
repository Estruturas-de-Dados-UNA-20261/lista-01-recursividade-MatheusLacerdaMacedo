package exercicios;

import java.util.Scanner;

public class DecimalParaBinario {

    public static void converterBinario(int n) {
        if (n == 0) {
            return;
        }

        converterBinario(n / 2);
        System.out.print(n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número decimal: ");
        int numero = sc.nextInt();

        System.out.print("Representação binária: ");

        if (numero == 0) {
            System.out.print("0");
        } else {
            converterBinario(numero);
        }

        sc.close();
    }
}