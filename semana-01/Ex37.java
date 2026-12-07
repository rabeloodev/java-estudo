public class Ex37 {
    public static void main(String[] args) {

        int n = 5; 

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.err.println("--------------------");

        int n2 = 6;

        for (int i = n2 - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
// Calculo : O código utiliza dois loops aninhados para imprimir um padrão de asteriscos. O primeiro loop externo itera de 1 até n (5), e o loop interno imprime a quantidade correspondente de asteriscos em cada linha, resultando em um triângulo crescente. Em seguida, há uma linha separadora, e o segundo conjunto de loops imprime um triângulo decrescente de asteriscos, começando de n2 - 1 (5) até 1.