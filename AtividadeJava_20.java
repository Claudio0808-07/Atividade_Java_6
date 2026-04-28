package ExercíciosJava_06;

import java.text.DecimalFormat;
import java.util.Scanner;

public class AtividadeJava_20 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        DecimalFormat df=new DecimalFormat("R$0.00");
        String price, closeCommand="fechar";
        double priceTotal=0, priceConvert;
        System.out.printf("""
                Insira os valores dos produtos:
                >Digitar ''%s'' irá encerrar o programa
                e mostrar o resultado<%n""", closeCommand);
        do {
            price=scan.nextLine();
            try {
                if(price.startsWith("R$")){
                    price=price.replace("R$", "");
                }
                if(price.contains(",")){
                    price=price.replace(",", ".");
                }
                priceConvert=Double.parseDouble(price);
                priceTotal=priceTotal+(priceConvert);
                System.out.printf("""
                        Valor total atual: %s
                        Próximo valor:
                        >Ou ''%s'' para finalizar<%n""", df.format(priceTotal), closeCommand);
            } catch (NumberFormatException e){
                if(!price.equals(closeCommand)){
                    System.out.printf("""
                            Uma informação inválida foi inserida,
                            tente novamente:
                            >Para valores, use apenas números ou R$ no início<
                            >Para finalizar, use ''%s'' <%n""", closeCommand);
                }
            }
        } while(!price.equals(closeCommand));
        if(priceTotal>0){
            System.out.printf("Valor total: %s%n", df.format(priceTotal));
            if(priceTotal>500){
                System.out.println("Desconto disponível: 10%");
                priceTotal=priceTotal*0.90;
            } else {
                System.out.println("Desconto não disponível.");
            }
            System.out.printf("Valor final: %s", df.format(priceTotal));
        } else {
            System.out.println("""
                    O valor total se tornou inválido ou o programa
                    encerrou sem valores.""");
        }
        scan.close();
    }
}
