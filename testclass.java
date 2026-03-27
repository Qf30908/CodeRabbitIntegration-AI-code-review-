// File: Main.java

public class Main {

    public static void main(String[] args) {
        System.out.println("Pershendetje nga Java!");

        int a = 10;
        int b = 5;

        int shuma = mbledh(a, b);
        int diferenca = zbrit(a, b);

        System.out.println("Shuma: " + shuma);
        System.out.println("Diferenca: " + diferenca);
    }

    // Metodë për mbledhje
    public static int mbledh(int x, int y) {
        return x + y;
    }

    // Metodë për zbritje
    public static int zbrit(int x, int y) {
        return x - y;
    }
}
