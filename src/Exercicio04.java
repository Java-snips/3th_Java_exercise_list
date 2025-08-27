public class Exercicio04 {
    public static void main(String[] args) {
        int a = 15;
        int b = 23;
        boolean sim = true;
        boolean nao = false;

        System.out.println("""
            -- Comparacoes:
            %d > %d: %b
            %d < %d: %b
            %d == %d: %b
            %d != %d: %b
            """.formatted(a, b, a > b, a, b, a < b, a, b, a == b, a, b, a != b));

        System.out.println("""
            -- Logicos:
            %b && %b: %b
            %b || %b: %b
            !%b: %b
            """.formatted(sim, nao, sim && nao, sim, nao, sim || nao, sim, !sim));

        System.out.println("""
            -- Mix:
            (%d < %d) && (%b): %b
            (%d == %d) || (%b): %b
            """.formatted(a, b, sim, (a < b) && sim, a, b, nao, (a == b) || nao));
    }
}
