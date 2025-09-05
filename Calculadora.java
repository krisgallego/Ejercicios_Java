import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero entero: ");
        Integer numero = scanner.nextInt();
        long factorial = 1;

        for(Integer i=1; i<=numero; i++){
            factorial *= i;
        }

        System.out.print("El factorial de " + numero + " es " + factorial);

        scanner.close();

    }
}
