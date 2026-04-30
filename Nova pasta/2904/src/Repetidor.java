public class Repetidor {
    public static void main(String[] args) {
       imprimirRepitir("java", 4);
    }

    public static void imprimirRepitir(String palavra, int quantidade) {

        for (int i = 1; i <= quantidade; i++) {
            System.out.println(palavra);
        }

    }

}
