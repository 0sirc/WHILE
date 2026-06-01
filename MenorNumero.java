import java.util.Scanner;

public class MenorNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese números (0 para terminar):");

        int numero = sc.nextInt();

        if (numero == 0) {
            System.out.println("No se ingresaron números.");
            return;
        }

        int menor = numero;

        while (numero != 0) {
            if (numero < menor)
                menor = numero;

            numero = sc.nextInt();
        }

        System.out.println("Menor número: " + menor);
    }
}