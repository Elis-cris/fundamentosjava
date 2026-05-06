import java.util.Scanner;

public class calcularPremio {
    public static void main(String[] args) throws Exception {

        int opcao;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.println("Digite a Opicao");
            System.out.println("1 - calclar bonus");
            System.out.println("2 - sair do sistema");
            opcao = teclado.nextInt();

            teclado.nextLine();

            switch (opcao) {

                case 1:
                    Operacao1();
                    break;
                case 2:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Operaçao Invalida");
            }
        } while (opcao != 2);

    }

    public static void Operacao1() {
        String nomeFuncionario;
        int anosDeEmpresa;
        double bonus;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o nome do funcionario");
        nomeFuncionario = teclado.nextLine();

        System.out.println("quantos anos de empresa tem o esse funcionario?");
        anosDeEmpresa = teclado.nextInt();

        bonus = calcularPremio(anosDeEmpresa);

        if (nomeFuncionario.equals("gerente")) {
            bonus = bonus + 1000;
        }

        System.out.println("Bonus de R$" + bonus);
    }

    public static double calcularPremio(int anosTrabalados) {
        return anosTrabalados * 200;

    }

}
