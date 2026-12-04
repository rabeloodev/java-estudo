public class Ex29 {
    public static void main(String[] args) {
        int contador = 0;

        for (int i = 0; i < 3; i++) {
            contador++;
            System.out.println("Contador: " + contador);
        }

        contador += 10;
        System.out.println("Contador: " + contador);
    }
}
// Explicação do código: O código acima é um programa que utiliza um loop `for` para incrementar a variável `contador` três vezes. A cada iteração do loop, o valor de `contador` é incrementado em 1 e impresso no console. Após o loop, o valor de `contador` é incrementado em 10 e impresso novamente. O resultado final será a impressão dos valores de `contador` após cada incremento.