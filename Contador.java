import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Integer positivos=0, negativos=0, ceros=0;

        for(Integer i=1; i<=10; i++){
            System.out.print("Ingrese el numero " + i + " : ");
            Integer numero = scanner.nextInt();

            if(numero>0){
                positivos++;
            } else if(numero<0){
                negativos++;
            } else {
                ceros++;
            }
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);

        scanner.close();
        
    }
}
