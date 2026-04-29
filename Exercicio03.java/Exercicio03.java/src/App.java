//Nome:Artur Bigao Machado Goncalves
//Matricula:1261941965

public class App {

    public static int encontrarMaior(int[] vetor) {

        int maiorValor;

        maiorValor = vetor[0];

        for (int i = 0; i < vetor.length; i++) {

            if (vetor[i] > maiorValor) {
                maiorValor = vetor[i];
            }

        }

        return maiorValor;
    }

    public static void main(String[] args) {

        int[] numeros = new int[5];

        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        int resultado;

        resultado = encontrarMaior(numeros);

        System.out.println("Maior número: " + resultado);
    }
}
