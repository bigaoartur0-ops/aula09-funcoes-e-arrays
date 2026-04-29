//Nome:Artur Bigao Machado Goncalves
//Matricula:1261941965

public class App {

    public static void imprimirArray(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i]);
        }
    }

    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50};

        imprimirArray(numeros);
    }
}
