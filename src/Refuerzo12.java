import java.util.Scanner;

public class Refuerzo12 {
    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in); 
        int a, b; 

        //pedir datos a usuario 
        System.out.println("Introduzca entero"); 
        a = teclado.nextInt(); 
        System.out.println("Introduzca otro entero"); 
        b = teclado.nextInt(); 
        teclado.close();
       
        if ((a % 2 == 0) || (b % 2 == 0)){
            System.out.println("Al menos un número es par"); 
        }      
    }

}
