import java.util.Scanner;

public class Refuerzo6 {
    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in); 
        int a, b; 

        //pedir datos a usuario 
        System.out.println("Introduzca entero"); 
        a = teclado.nextInt(); 
        System.out.println("Introduzca otro entero"); 
        b = teclado.nextInt(); 
        teclado.close();
       
        //comprobar si el divisor es cero 
        if (b != 0){
            System.out.printf("%d / %d = %d", a, b, a / b); 
        }else{
            System.out.println("¡ Error: No se puede dividir entre cero !");  
        }        
    }

}
