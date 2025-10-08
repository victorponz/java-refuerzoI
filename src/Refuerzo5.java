import java.util.Scanner;

public class Refuerzo5 {
    public static void main(String[] args) {
        int numero, numero2;
        
        Scanner miEscaner = new Scanner(System.in);

        System.out.println("Introduzca un número");
        numero = miEscaner.nextInt();

        if (numero == 0) {
            System.out.println("El producto de 0 por cualquier número es 0");
        }else{
            System.out.println("Introduzca otro número");
            numero2 = miEscaner.nextInt();
            System.out.printf("El resultado de multiplicar %d * %d es %d", numero, numero2 , numero * numero2);
         }
        miEscaner.close();
    }
}
