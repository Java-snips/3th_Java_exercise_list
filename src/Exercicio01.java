public class Exercicio01 {
    public static void main(String[] args) throws Exception {
        byte numByte = 127;
        short numShort = 32767;
        int numInt = 2147483647;
        long numLong = 922337202;
        float numFLoat = 0.9876543f;
        double numDouble = 3.146790f;
        char characterChar = 'a';
        boolean statusBool = false;

        System.out.println("""
                        byte: %d
                        short: %d
                        int: %d
                        long: %d
                        float: %f
                        double: %f
                        char: %c
                        boolean: %b
                """.formatted(numByte, numShort, numInt, numLong, numFLoat, numDouble, characterChar, statusBool));
    }
}
