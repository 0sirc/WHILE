import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double nota;
        double suma = 0;
        int cantidad = 0;

        System.out.println("Ingrese notas (-1 para terminar):");

        while (true) {
            nota = sc.nextDouble();

            if (nota == -1)
                break;

            suma += nota;
            cantidad++;
        }

        if (cantidad > 0)
            System.out.println("Promedio: " + (suma / cantidad));
        else
            System.out.println("No se ingresaron notas.");
    }
}