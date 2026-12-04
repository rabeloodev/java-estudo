public class Ex28 {
    public static void main(String[] args) {
        int tabuada = 7;

        for (int n = 1; n <= 10; n++) {
            int resultado = tabuada * n;
            System.out.println(tabuada + " x " + n + " = " + resultado);
        }
    }
}
// Explicação do código: O código acima é um programa que utiliza um loop `for` para calcular e imprimir a tabuada do número 7. A variável `tabuada` é inicializada com o valor 7, e o loop itera de 1 a 10. Em cada iteração, o resultado da multiplicação de `tabuada` pelo índice `n` é calculado e impresso no console no formato "7 x n = resultado".