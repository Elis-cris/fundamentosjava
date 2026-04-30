import java.util.Scanner;

public class Conversor {
   public static void main(String[] args) throws Exception{
   
    int segundos;
    int horas;
    int minutos;
    int segundosRestantes;
    

    Scanner teclado = new Scanner(System.in);

    System.out.println("Digite um tempo em sagudos");
    segundos = teclado.nextInt();

    horas = segundos / 3600;
    segundosRestantes = segundos % 3600;
    minutos = segundosRestantes / 60;
    segundosRestantes = segundosRestantes % 60;

    System.out.println("Tempo total: " + horas + "h" + minutos +  "min"+ segundosRestantes + "s");

  

   }
   
    
}
