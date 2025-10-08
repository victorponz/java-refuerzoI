import java.util.Scanner;

public class Refuerzo2 {
    public static void main(String[] args) {
        int numero;
        Scanner miEscaner = new Scanner(System.in);
        
        System.out.println("Introduzca un número");
        numero = miEscaner.nextInt();
        miEscaner.close();
        
        if (numero % 2 == 0){
            System.out.println("El número es par");
        }
    }
}
