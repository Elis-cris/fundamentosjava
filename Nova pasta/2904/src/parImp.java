public class parImp {
    public static void main(String[] args) {

        boolean eNumeroPar =  ePar(2);

        System.out.println(eNumeroPar);

        
    }
    public static boolean ePar(int numero) {
        if (numero % 2 == 0) {
            return true;
        }else {
            return false;
        }


    }
}
