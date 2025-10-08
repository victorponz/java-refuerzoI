import java.util.Scanner;

public class Refuerzo21 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        float grosor;
        int altura;
        int dobleces = 0;
        System.out.println("Ingrese el grosor de la hoja y la altura del edificio:");

        grosor = teclado.nextFloat() ;
        altura = teclado.nextInt();

        //Pasar el grosor de micras (10^-6) a metros que es la unidad de medida de la altura
        grosor *= 0.000001f;
        while (grosor <  altura){
            //Cada vez que doblamos, se dobla el grosor
            grosor *= 2;
            //Y hacemos una nueva doblez
            dobleces++;
        }
        System.out.println(dobleces);
    }
}
