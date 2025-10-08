import java.util.Scanner;

public class Refuerzo10 {
    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in); 
        int a; 

        //pedir datos a usuario 
        System.out.println("Introduzca entero"); 
        a = teclado.nextInt(); 
    
        teclado.close();
       
        
        if ((a % 2 != 0) && (a % 3 != 0)){
            System.out.printf("El número %d NO es múltiplo de 2 ni de 3", a); 
        }     
    }

}
