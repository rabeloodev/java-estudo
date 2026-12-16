public class E46 {

    static int celsiusParaFahrenheit(int c)  {

        return (c * 9 / 5) + 32; 

    }

    public static void main(String[] args) {

        System.out.println("Conversor de temperatura");

        System.out.println("0 °C em Fahrenheit: " + celsiusParaFahrenheit(0));
        System.out.println("37 °C em Fahrenheit: " + celsiusParaFahrenheit(37));
        System.out.println("100 °C em Fahrenheit: " + celsiusParaFahrenheit(100));

    }
}
