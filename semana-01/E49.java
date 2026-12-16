public class E49 {
    public static void main(String[] args) {
        int x = 0;
        {
            x = 1;
            System.out.println("primeiro bloco: " + x);
        }
        {
            x = 2;
            System.out.println("segundo bloco: " + x);
        }
    }
}