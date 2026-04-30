import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        double imc;
        double peso;
        double altura;

        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Insiri o seu peso:");
        peso = teclado.nextDouble();

        System.out.println( "digite sua altura ");
        altura = teclado.nextDouble();

        imc = peso / Math.pow(altura, 2);
        System.out.println("O IMC é " + imc);
    }
}
