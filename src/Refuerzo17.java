import java.util.Scanner;

public class Refuerzo17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n1, n2;
        // pedir datos
        System.out.println("Introduzca un número entero ");
        n1 = teclado.nextInt();
        
        System.out.println("Introduzca otro número entero ");
        n2 = teclado.nextInt();
        teclado.close();

        if (n1 == n2)
            System.out.println("Ambos números son iguales");
        else if (n1 > n2)
            System.out.println("El número " + n1 + " es mayor ");
        else
            System.out.println("El número " + n2 + " es mayor ");
    }

}
