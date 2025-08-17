import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numeroAluno, numeroMaisAlto = 0, numeroMaisBaixo = 0;
        double altura, maisAlto = Double.MIN_VALUE, maisBaixo = Double.MAX_VALUE;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número do aluno: ");
            numeroAluno = scanner.nextInt();

            System.out.print("Altura do aluno (cm): ");
            altura = scanner.nextDouble();

            if (altura > maisAlto) {
                maisAlto = altura;
                numeroMaisAlto = numeroAluno;
            }
            if (altura < maisBaixo) {
                maisBaixo = altura;
                numeroMaisBaixo = numeroAluno;
            }
        }

        System.out.println("Aluno mais alto: Número " + numeroMaisAlto + ", Altura " + maisAlto + " cm");
        System.out.println("Aluno mais baixo: Número " + numeroMaisBaixo + ", Altura " + maisBaixo + " cm");
    }
}
