import java.util.Scanner;

public class Multiplicar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        Integer numero = scanner.nextInt();

        for(Integer i=1; i<=10; i++){
            System.out.println(numero + " x " + i + " = " + (numero*i));
        }

        scanner.close();

    }
}
