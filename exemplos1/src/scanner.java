import java.util.Scanner;

public class scanner {

  public static void main(String[] args) throws Exception {
    
    String nome ;
    int idade;
    double altura;
    String cidade;

    Scanner teclado = new Scanner(System.in);

    System.out.println( "Qual seu nome?" );
    nome = teclado .nextLine();
    System.out.println("ola,"+ nome );



    System.out.println( "Qual sua idade?" );
    idade = teclado.nextInt();
    System.out.println("Qual sua,"+ idade  + "anos");

    System.out.println("Qual sua altura ");
    altura = teclado.nextDouble();
    System.out.println(" "+ altura+ " " );

    teclado.nextLine();

    System.out.println("Qual é sua cidade");
    cidade = teclado.nextLine();
    System.out.println("onde voce mora"+  idade);



  }
}