public class Ex36 {
    public static void main(String[] args) {
        // FizzBuzz 
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}
// Calculo : O código utiliza um loop for para iterar de 1 a 30. Dentro do loop, ele verifica as condições usando operadores de módulo (%) para determinar se o número atual é divisível por 3, 5 ou ambos. Dependendo da condição atendida, ele imprime a saída correspondente.