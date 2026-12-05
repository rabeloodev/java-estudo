public class Ex33 {
    public static void main(String[] args) {
        // Ano bissexto 
        int ano = 2020;

        if (ano % 4 == 0 && ano % 100 != 0 || ano % 400 == 0 ) {
            System.out.println("É bissexto");
        } else {
            System.out.println("Não é bissexto");
        }
    }
}
