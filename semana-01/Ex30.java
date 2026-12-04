public class Ex30 {
    public static void main(String[] args) {

        int pares = 0; int impares = 0;

        for (int i = 0; i < 20; i++) {
            i += 1;
            pares++;    
        }

        for (int n = 0; n < 20; n++) {
            if (n % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }
        System.out.println("Pares: " + pares);
        System.out.println("Ímpares: " + impares);
    }
}
// Explicação do código: O código acima é um programa que utiliza dois loops `for` para contar a quantidade de números pares e ímpares entre 0 e 19. No primeiro loop, a variável `pares` é incrementada a cada iteração, mas o incremento de `i` dentro do loop faz com que ele conte apenas os números pares. 

// No segundo loop, a variável `pares` é incrementada quando o número é par e a variável `impares` é incrementada quando o número é ímpar. Ao final, o programa imprime a quantidade de números pares e ímpares encontrados.
