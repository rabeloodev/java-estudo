import java.util.Scanner;

public class E48 {
    static String classificar(double n) {
        
        if (n > 0) {
            return "positivo";
        } else {
            return "negativo";
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe um número: ");
        double numero = scanner.nextDouble();

        System.out.println(classificar(numero));

        scanner.close();
    }
}
