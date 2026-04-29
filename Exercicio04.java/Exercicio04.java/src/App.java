//Nome:Artur Bigao Machado Goncalves
//Matricula:1261941965

public class App {

    public static int contarPares(int[] vetor) {

        int contador = 0;

        for (int i = 0; i < vetor.length; i++) {

            if (vetor[i] % 2 == 0) {
                contador = contador + 1;
            }

        }

        return contador;
    }

    public static void main(String[] args) {

        int[] numeros = {10, 15, 20, 25, 30};

        int resultado = contarPares(numeros);

        System.out.println("Quantidade de pares: " + resultado);
    }
}