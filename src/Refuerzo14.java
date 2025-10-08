import java.util.Scanner;

public class Refuerzo14 {
    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in); 
        int a, b; 

        //pedir datos a usuario 
        System.out.println("Introduzca entero"); 
        a = teclado.nextInt(); 
        System.out.println("Introduzca otro entero"); 
        b = teclado.nextInt(); 
        teclado.close();
       
        if (!(a > 0) && !(b > 0)){
            System.out.println("Ninguno es positivo"); 
        }else if ((a > 0) && (b > 0)){
            System.out.println("Los dos son positivos"); 
        }else{
            System.out.println("Alguno es positivo"); 
        }
    }

}
