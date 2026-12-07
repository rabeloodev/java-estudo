public class Ex38 {
    public static void main(String[] args) {

        int n = 29; boolean isPrime = true;
        // Número primo        

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println(n + " primo");
        } else {
            System.out.println(n + " não é primo");
        }
    }
}
