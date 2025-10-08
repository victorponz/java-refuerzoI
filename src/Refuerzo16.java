import java.util.Scanner;

public class Refuerzo16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int a, b, c, maximo;

        // pedir datos a usuario
        System.out.println("Introduzca tres enteros");
        a = teclado.nextInt();
        b = teclado.nextInt();
        c = teclado.nextInt();
        teclado.close();

        if (a > b) {
            maximo = a;
        } else {
            maximo = b;
        }
        if (c > maximo) {
            maximo = c;
        }
        System.out.println("I. El máximo es: " + maximo);
        
        //Otra forma de hacerlo
        if(a > b && a > c){
            maximo = a;
        }else if(b > a && b > c){
            maximo = b;  
        }else {
           maximo = c;
        }        
        System.out.println("II. El máximo es: " + maximo);
    } 
}


