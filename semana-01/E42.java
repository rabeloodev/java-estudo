import java.util.Scanner;
public class E42 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("Variáveis primitivas");
            System.out.print("Qual é a sua idade? ");
            int idade = scanner.nextInt();

            System.out.print("Qual a sua altura? ");
            double altura = scanner.nextDouble();

            System.out.print("Inicial do nome? ");
            char inicial = scanner.next().charAt(0);

            System.out.print("Está na faculdade? ");
            boolean estudando = scanner.nextBoolean();

            System.out.print("Mora em qual cidade? ");
            String cidade = scanner.next();

            System.out.println(idade + " " + altura + " " + inicial + " " + estudando + " " + cidade);
        }
    }
}
