import java.util.Scanner;

public class Refuerzo15 {
    /*
     * Horas = segundos / 3600 --> 1h tiene 3600 s * aMinutos = (segundos Mod 3600) / 60 --> del resto de segundos de la hora, sacamos min 
     * a Segundos = ((segundos Mod 3600) Mod 60) -> del resto de segundos de los minutos, sacamos los segundos que quedan 
    */ 

    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in); 
        int tiempo;
        int minutos, segundos, horas;

        //pedir datos a usuario 
        System.out.println("Introduzca el tiempo en segundos"); 
        tiempo = teclado.nextInt(); 
       
        teclado.close();
        
        horas = tiempo / 3600;
        minutos = (tiempo % 3600) / 60;
        segundos = (tiempo % 3600) % 60;
        System.out.printf("%d:%d:%d", horas, minutos, segundos);
    }

}
