public class Ex35 {
    public static void main(String[] args) {
        // Fatorial de 5 

        int n = 5; int fatorial = 1;

        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }
        System.out.println(fatorial);

        // Fatorial de 10 com long 

        long n2 = 10; long fatorial2 = 1;
        for (long i = 1; i <= n2; i++) {
            fatorial2 *= i;
        }
        System.out.println(fatorial2);
    }
}