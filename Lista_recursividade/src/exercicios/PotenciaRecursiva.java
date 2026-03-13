package exercicios;

public class PotenciaRecursiva {

    public static int potencia(int x, int n) {
        if (n == 0) {
            return 1;
        }
        
        return x * potencia(x, n - 1);
    }

    public static void main(String[] args) {
        int x = 2;
        int n = 5;

        int resultado = potencia(x, n);
        System.out.println("Resultado: " + resultado);
    }
}
