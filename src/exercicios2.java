import java.util.Locale;
import java.util.Scanner;

public class exercicios2 {
    public static void main (String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int x, y;

        System.out.println("Digite os numeros");

        x = sc.nextInt();
        y = sc.nextInt();

        if (x % y == 0) {
            System.out.println("Sao Multiplos");
        }

        else if (y % x == 0) {
            System.out.println("Sao Multiplos");
        }

        else {
            System.out.println("NAO SAO MULTIPLOS");
        }

        sc.close();
    }
}
