public class E50 {
    public static void main(String[] args) {
        double nota = 7.6;
        
        int castNota = (int) nota;
        long roundNota = Math.round(nota);
        double floorNota = Math.floor(nota);

        double negativa = -7.6;

        int castNegativa = (int) negativa;
        long roundNegativa = Math.round(negativa);
        double floorNegativa = Math.floor(negativa);

        System.out.println(castNota);
        System.out.println(roundNota);
        System.out.println((int) floorNota);

        System.out.println(castNegativa);
        System.out.println(roundNegativa);
        System.out.println((int) floorNegativa);
    }
}

// (int) remove a parte decimal, aproximando de zero. 
// Math.round arredonda para o inteiro mais próximo.
// Math.floor arredonda para o inteiro inferior, ou seja, em direção ao menor valor. 