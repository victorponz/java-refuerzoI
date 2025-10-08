import java.util.Scanner;

public class Refuerzo20 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        float saldo;
        float cambio;
        System.out.println("Introduce el saldo y el cambio mensual: ");
        saldo = teclado.nextFloat();
        cambio = teclado.nextFloat();

        if (saldo + cambio < 0){
            System.out.println("NO");
        }else{
            System.out.println("SÍ");
        }
    }
}
