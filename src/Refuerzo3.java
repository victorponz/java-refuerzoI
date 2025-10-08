import java.util.Scanner;

public class Refuerzo3 {
    public static void main(String[] args) {
        int dividendo, divisor;
        Scanner miEscaner = new Scanner(System.in);
        
        System.out.println("Introduzca un número");
        dividendo = miEscaner.nextInt();
        
        System.out.println("Introduzca otro número");
        divisor = miEscaner.nextInt();
        
        miEscaner.close();
        
        if (dividendo % divisor == 0){
            System.out.printf("El número %d es múltiplo de %d", dividendo, divisor);
        }else{
            System.out.printf("El número %d no es múltiplo de %d", dividendo, divisor);
        }

    }
}
