public class ex5 {
    public static void main(String[] args) {
        exibirBoletim("mario", 9.0, 5.5);
        exibirBoletim("jaoa", 10, 8.5);
        exibirBoletim("pedro", 8.0, 7.0);
        

    }
    public static void exibirBoletim(String nome, double nota1, double nota2 ){
        double mediaCalculada = (nota1 + nota2) /2 ;
        System.out.println("o aluno|" + nome + "| fico com a media|"  + mediaCalculada + "|");
        
    }
}

