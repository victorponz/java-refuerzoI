import java.util.Scanner;

public class Refuerzo4 {
    public static void main(String[] args) {
        int numero, numero2;
        
        Scanner miEscaner = new Scanner(System.in);

        System.out.println("Introduzca un número");
        numero = miEscaner.nextInt();


        if (numero % 10 == 0) {
            System.out.printf("El número %d es múltiplo de 10", numero);
            System.out.println("Introduzca otro número");
            numero2 = miEscaner.nextInt();
            if (numero2 % 10 == 0) {
                System.out.printf("El número %d es múltiplo de 10", numero2);
            }
        }
        miEscaner.close();
    }
}
