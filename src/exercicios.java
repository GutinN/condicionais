import java.util.Locale;
import java.util.Scanner;

public class exercicios {
    public static void main (String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int valor;

        valor = sc.nextInt();

        if (valor % 2 == 0) {
            System.out.println("Par");
        }

        else {
            System.out.println("Impar");
        }

        sc.close();
    }
}
