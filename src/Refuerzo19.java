import java.util.Scanner;

public class Refuerzo19 {
    public static void main(String[] args) {
            //Radares de tramo: la entrada es la distancia que separa los dos puntos (en k), la velocidad máxima
            //permitida (en k/h) y el tiempo que ha tardado en recorrer el tramo. Si la velocidad media es mayor a
            //la permitida en un 20% debe imprimir: MULTA, si es mayor al 20%, PUNTOS y en otro caso OK
            Scanner teclado = new Scanner(System.in);
            System.out.println("Introduzca la distancia, la velocidad máxima y el tiempo que ha tardado");
            int metros = teclado.nextInt();
            int maxima = teclado.nextInt();
            int segundos = teclado.nextInt();
            float kilometros;
            float horas;
            float media;

            //Primero hay que unificar las unidades y pasar los segundos a horas:
            horas = (float) segundos / (60 * 60);
            //Ahora los metros a kilómetros
            kilometros = (float) metros / 1000;
            //Ahora dividimos para calcular la media
            media = kilometros / horas;

            if (media <= maxima){
                System.out.println("OK");
            }else if (media  <=  maxima * 1.2f){
                System.out.println("MULTA");
            }else{
                System.out.println("PUNTOS");
            }
        }


}
