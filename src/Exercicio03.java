public class Exercicio03 {
    public static void main(String[] args) {
        int valorInt = 978;
        byte valorByte = (byte) valorInt;

        System.out.println("int %d > byte: %d".formatted(valorInt, valorByte));
        System.out.println("// Byte so vai até 127, o valor foi perdido");

        double valorDouble = 162735162.938462517;
        float valorFloat = (float) valorDouble;

        System.out.println("\ndouble %f > float: %f".formatted(valorDouble, valorFloat));
        System.out.println("// Perdeu precisao depois do ponto decimal");

        float valorFloat2 = 123.999f;
        int valorInt2 = (int) valorFloat2;

        System.out.println("\nfloat %f -> int: %d".formatted(valorFloat2, valorInt2));
        System.out.println("// Cortou a parte decimal sem arredondar");

        long valorLong = 198765432345678L;
        short valorShort = (short) valorLong;

        System.out.println("\nlong %d -> short: %d".formatted(valorLong, valorShort));
        System.out.println("// Short aguenta só até 32767,  perdeu informacao");
    }
}
