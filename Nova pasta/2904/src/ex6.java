public class ex6 {
    public static void main(String[] args) {
        aplicarDesconto("tv", 2000);
        
        aplicarDesconto("fogao", 1200);
    }
    public static void aplicarDesconto(String nomeProduto, double precoOriginal){
        double  desconto = precoOriginal * 0.3;
        double precoFinal = precoOriginal - desconto;
        System.out.println("Promocao!");
        System.out.println("o produto " + nomeProduto + "caiu de R$ " + precoOriginal);
        System.out.println("para R$ + precoFinal");


    }
}
