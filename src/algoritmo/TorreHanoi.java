package algoritmo;
import java.util.Scanner;


public class TorreHanoi {	
	public static void calculaHanoi(int n, String A, String B, String C) {
		if(n == 1) {
			System.out.println("Move disco " + n + " de " + A+ " para " + C);
			return;
		}
		calculaHanoi(n - 1,A,C,B);
		System.out.println("Move disco " + n + " de " + A + " para " + C);
		calculaHanoi(n - 1,B,A,C);
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digita um numero ai fi: ");
		int n = scanner.nextInt();
		String A = "A";
		String B = "B";
		String C = "C";
		calculaHanoi(n, A, B ,C);
		scanner.close();
		
	}

}
