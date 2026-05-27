import java.util.Scanner;

public class Recursividade {

    // 1. Fatorial
    public static int fatorial(int n) {

        if (n == 0) {
            return 1;
        }

        return n * fatorial(n - 1);
    }

    // 2. Soma dos números naturais
    public static int somaNaturais(int n) {

        if (n == 0) {
            return 0;
        }

        return n + somaNaturais(n - 1);
    }

    // 3. Fibonacci
    public static int fibonacci(int n) {

        if (n == 0 || n == 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 4. Potência
    public static int potencia(int x, int y) {

        if (y == 0) {
            return 1;
        }

        return x * potencia(x, y - 1);
    }

    // 5. Contagem regressiva
    public static void contagemRegressiva(int n) {

        if (n < 0) {
            return;
        }

        System.out.println(n);

        contagemRegressiva(n - 1);
    }

    // 6. Palíndromo
    public static boolean palindromo(String texto, int inicio, int fim) {

        if (inicio >= fim) {
            return true;
        }

        if (texto.charAt(inicio) != texto.charAt(fim)) {
            return false;
        }

        return palindromo(texto, inicio + 1, fim - 1);
    }

    // 7. Inversão de String
    public static String inverter(String texto) {

        if (texto.isEmpty()) {
            return "";
        }

        return inverter(texto.substring(1)) + texto.charAt(0);
    }

    // 8. Multiplicação por soma sucessiva
    public static int multiplicacao(int a, int b) {

        if (b == 0) {
            return 0;
        }

        return a + multiplicacao(a, b - 1);
    }

    // 9. Soma por intervalo
    public static int somaIntervalo(int n, int m) {

        if (n == m) {
            return n;
        }

        return n + somaIntervalo(n + 1, m);
    }

    // 10. Ordem crescente
    public static void ordemCrescente(int n) {

        if (n == 0) {
            System.out.println(0);
            return;
        }

        ordemCrescente(n - 1);

        System.out.println(n);
    }

    // 11A. Soma dos elementos do vetor
    public static int somaVetor(int[] vetor, int tamanho) {

        if (tamanho == 0) {
            return 0;
        }

        return vetor[tamanho - 1] + somaVetor(vetor, tamanho - 1);
    }

    // 11B. Maior elemento do vetor
    public static int maiorVetor(int[] vetor, int tamanho) {

        if (tamanho == 1) {
            return vetor[0];
        }

        int maior = maiorVetor(vetor, tamanho - 1);

        if (vetor[tamanho - 1] > maior) {
            return vetor[tamanho - 1];
        }

        return maior;
    }

    // 11C. Menor elemento do vetor
    public static int menorVetor(int[] vetor, int tamanho) {

        if (tamanho == 1) {
            return vetor[0];
        }

        int menor = menorVetor(vetor, tamanho - 1);

        if (vetor[tamanho - 1] < menor) {
            return vetor[tamanho - 1];
        }

        return menor;
    }

    // 11D. Média do vetor
    public static double mediaVetor(int[] vetor, int tamanho) {

        return (double) somaVetor(vetor, tamanho) / tamanho;
    }

    // 12A. Verificar matriz simétrica
    public static boolean simetrica(int[][] matriz, int i, int j) {

        if (i == matriz.length) {
            return true;
        }

        if (matriz[i][j] != matriz[j][i]) {
            return false;
        }

        if (j < matriz.length - 1) {
            return simetrica(matriz, i, j + 1);
        }

        return simetrica(matriz, i + 1, 0);
    }

    // 12B. Transpor matriz
    public static void transpor(int[][] matriz, int i, int j) {

        if (i == matriz.length) {
            return;
        }

        if (j > i) {

            int temp = matriz[i][j];
            matriz[i][j] = matriz[j][i];
            matriz[j][i] = temp;
        }

        if (j < matriz.length - 1) {
            transpor(matriz, i, j + 1);
        } else {
            transpor(matriz, i + 1, 0);
        }
    }

    // Mostrar matriz
    public static void imprimirMatriz(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print(matriz[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("   Exercício de Recursividade");
        System.out.println("   Desenvolvido por EricIkeda1");
        System.out.println("==================================");

        // 1
        System.out.println("\n1. Fatorial");
        System.out.println("5! = " + fatorial(5));

        // 2
        System.out.println("\n2. Soma Naturais");
        System.out.println("Soma até 5 = " + somaNaturais(5));

        // 3
        System.out.println("\n3. Fibonacci");
        System.out.println("Fibonacci posição 6 = " + fibonacci(6));

        // 4
        System.out.println("\n4. Potência");
        System.out.println("2^4 = " + potencia(2, 4));

        // 5
        System.out.println("\n5. Contagem Regressiva");
        contagemRegressiva(5);

        // 6
        System.out.println("\n6. Palíndromo");

        String palavra = "arara";

        if (palindromo(palavra, 0, palavra.length() - 1)) {
            System.out.println(palavra + " é palíndromo");
        } else {
            System.out.println(palavra + " não é palíndromo");
        }

        // 7
        System.out.println("\n7. Inverter String");
        System.out.println(inverter("Java"));

        // 8
        System.out.println("\n8. Multiplicação");
        System.out.println("3 x 4 = " + multiplicacao(3, 4));

        // 9
        System.out.println("\n9. Soma Intervalo");
        System.out.println("1 até 4 = " + somaIntervalo(1, 4));

        // 10
        System.out.println("\n10. Ordem Crescente");
        ordemCrescente(5);

        // Vetor
        int[] vetor = {2, 8, 1, 10, 5};

        // 11A
        System.out.println("\n11A. Soma Vetor");
        System.out.println(somaVetor(vetor, vetor.length));

        // 11B
        System.out.println("\n11B. Maior Vetor");
        System.out.println(maiorVetor(vetor, vetor.length));

        // 11C
        System.out.println("\n11C. Menor Vetor");
        System.out.println(menorVetor(vetor, vetor.length));

        // 11D
        System.out.println("\n11D. Média Vetor");
        System.out.println(mediaVetor(vetor, vetor.length));

        // Matriz
        int[][] matriz = {
                {1, 2, 3},
                {2, 4, 5},
                {3, 5, 6}
        };

        // 12A
        System.out.println("\n12A. Matriz Simétrica");

        if (simetrica(matriz, 0, 0)) {
            System.out.println("A matriz é simétrica");
        } else {
            System.out.println("A matriz não é simétrica");
        }

        // 12B
        System.out.println("\n12B. Matriz Transposta");

        System.out.println("Matriz Original:");
        imprimirMatriz(matriz);

        transpor(matriz, 0, 0);

        System.out.println("Matriz Transposta:");
        imprimirMatriz(matriz);

        sc.close();
    }
}