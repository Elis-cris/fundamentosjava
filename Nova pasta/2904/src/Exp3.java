import java.util.Scanner;

public class Exp3 {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        String nome;
        double n1;
        double n2;
        System.out.println("Digite o nome do aluno");
        nome= teclado.nextLine();
        
        System.out.println("digite a nota 1 do aluno");
        n1 = teclado.nextDouble();

        System.out.println("dDigite a nota 2 do aluno");
        n2 = teclado.nextDouble();

        avliarAluno(nome, n1, n2);

        teclado.close();


    }
    public static void avliarAluno (String nome, double nota1, double nota2){

        double media = (nota1 + nota2)/ 2;
        if (media >= 7) {
            System.out.println("o aluno |"+ nome +"| foi APROVADO com a media|" + media +"|" );
        }else
        System.out.println("aluno|"+ nome+ "foi Reprovado com a media|" + media +"|");

    }

}

