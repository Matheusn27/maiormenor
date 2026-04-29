//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.



public class Main {
    public static void main(String[] args) {
        int[] valores = {10, 5, 8, 20, 3, 15};

        MaiorMenor mm = new MaiorMenor(valores);

        System.out.println("Maior valor: " + mm.getMaior());
        System.out.println("Menor valor: " + mm.getMenor());
    }
}