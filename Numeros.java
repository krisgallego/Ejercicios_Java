import java.util.Scanner;

public class Numeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero entero positivo: ");
        Integer numero = scanner.nextInt();

        for(Integer i=1; i<=numero; i++){
            if(i%2==0){
                System.out.println("El numero es par: " + i);
            } else {
                System.out.println("El numero es impar: " + i);
            }
        }

        scanner.close();
    }
}
