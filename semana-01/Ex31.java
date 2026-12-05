public class Ex31 {
    public static void main(String[]  args) {
        int soma = 0;

        for (int numero = 1; numero <= 100 ; numero++) {
            soma += numero;
        }
        System.out.println("A soma dos números de 1 a 100 é: " + soma);

        int multiplos = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                multiplos++;
            }
        }
        System.out.println("O número de múltiplos de 3 entre 1 e 100 é: " + multiplos);
    }
}
