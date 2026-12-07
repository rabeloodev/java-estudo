public class Ex40 {
    public static void main(String[] args) {
        // Fibonacci 
        int n = 10; int a = 0, b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
    }
}
// Calculo : O código utiliza um loop for para gerar e imprimir os primeiros n números da sequência de Fibonacci. Ele inicializa duas variáveis, a e b, com os dois primeiros números da sequência (0 e 1). A cada iteração, ele imprime o valor atual de a, calcula o próximo número da sequência somando a e b, e atualiza a e b para os próximos valores. O loop continua até que n números sejam impressos.