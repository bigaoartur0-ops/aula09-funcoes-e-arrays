//Nome:Artur Bigao Machado Goncalves
//Matricula:1261941965

public class App {

    public static int somarArray(int[] vetor) {
        int soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            soma = soma + vetor[i];
        }

        return soma;
    }

    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50};

        int resultado = somarArray(numeros);

        System.out.println("Soma: " + resultado);
    }
}
