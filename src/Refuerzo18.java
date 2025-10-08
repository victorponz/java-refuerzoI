import java.util.Scanner;

public class Refuerzo18 {
    public static void main(String[] args) {
        // 5 número pares siguientes a un número dado
        int numero;
        int empezar;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un número");
        numero = teclado.nextInt();

        if (numero % 2 != 0) {
            //Si es impar, debo empezar por el siguiente número par
            //Por ejemplo, del 5 paso al 6
            empezar = numero + 1;
        } else {
            //Si es par, empiezo por el siguiente par
            //Por ejemplo, del 6 paso al 8
            empezar = numero + 2;
        }
        for (int i = empezar; i < empezar + 10; i += 2){
            //Ya solo queda imprimirlos de 2 en 2
            System.out.println(i);
        }
    }
}
