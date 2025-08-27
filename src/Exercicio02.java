public class Exercicio02 {
    public static void main(String[] args) {
        int fNumInt = 10;
        int sNumInt = 5;

        float fNumFloat = 3.15f;
        float sNumFLoat = 6.42f;

        double fNumDouble = 1.93;
        double sNumDouble = 8.89;


        System.out.println("""
            -- INT - SOMA / SUBTRACAO

            Numero int 01: %d
            Numero int 02: %d

            Soma: %d
            Subtracao: %d
        """.formatted(fNumInt, sNumInt, fNumInt + sNumInt, fNumInt - sNumInt));


        System.out.println("""
           -- FLOAT - MULTIPLICACAO
           
           Numero float 01: %.2f
           Numero float 02: %.2f

           Multiplicacao: %.2f
        """.formatted(fNumFloat, sNumFLoat, fNumFloat * sNumFLoat));


        System.out.println("""
           -- DOUBLE - DIVISAO
           
           Numero double 01: %.2f
           Numero double 02: %.2f

           Divisao: %.2f
        """.formatted(fNumDouble, sNumDouble, fNumDouble / sNumDouble));
    }
}
