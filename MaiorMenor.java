
public class MaiorMenor {
    private int[] numeros;
    private int maior;
    private int menor;

    public MaiorMenor(int[] numeros) {
        this.numeros = numeros;
        calcularMaiorMenor();
    }

    private void calcularMaiorMenor() {
        if (numeros == null || numeros.length == 0) {
            throw new IllegalArgumentException("O array não pode ser vazio.");
        }

        maior = numeros[0];
        menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
    }

    public int getMaior() {
        return maior;
    }

    public int getMenor() {
        return menor;
    }
}
