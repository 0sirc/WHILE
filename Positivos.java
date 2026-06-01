import java.util.Scanner;

public class Positivos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int contador = 0;

        System.out.println("Ingrese números (0 para terminar):");

        while (true) {
            numero = sc.nextInt();

            if (numero == 0)
                break;

            if (numero > 0)
                contador++;
        }

        System.out.println("Cantidad de positivos: " + contador);
    }
}