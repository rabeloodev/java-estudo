public class Ex39 {
    public static void main(String[] args) {
        // Soma dos dígitos 

        int numero = 1234; int soma = 0;

        while (numero > 0) {
            soma += numero % 10;
            numero /= 10;
        }
        System.out.println("Soma dos dígitos: " + soma);
    }
}
// Calculo : O código utiliza um loop while para somar os dígitos de um número inteiro. A cada iteração, ele adiciona o último dígito do número à variável soma (usando o operador módulo %) e, em seguida, remove o último dígito do número (dividindo por 10). O loop continua até que o número seja reduzido a zero, e a soma final dos dígitos é impressa.