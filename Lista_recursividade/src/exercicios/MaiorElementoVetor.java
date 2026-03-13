package exercicios;

public class MaiorElementoVetor {
    public static int encontrarMaior(int[] v, int n) {
        if (n == 1) {
            return v[0];
        }
        int maiorDoRestante = encontrarMaior(v, n - 1);

        if (v[n - 1] > maiorDoRestante) {
            return v[n - 1];
        } else {
            return maiorDoRestante;
        }
    }

    public static void main(String[] args) {
        int[] vetor = {12, 45, 7, 91, 23};
        int n = vetor.length;
        
        int resultado = encontrarMaior(vetor, n);
        System.out.println("O maior elemento e: " + resultado);
    }
}
