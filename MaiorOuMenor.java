import java.util.Scanner;

public class MaiorOuMenor {

    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero de 1 a 10: ");

        int num1 = scanner.nextInt();

        System.out.println("Digite outro numero");

        int num2 = scanner.nextInt();

        if (num1 > 10 || num2 > 10) {

            System.out.println("Você digitou um numero maior que 10, por favor digite outro número!");

        }else if ( num1 > num2 ){

            System.out.println("O maior número é: " + num1);

        }else if ( num2 > num1 ){

            System.out.println("O maior número é: " + num2);

        }else {

            System.out.println("Você digitou um numero igual, por favor digite outro número!");

        }
        if ( num1 < num2 ){

            System.out.println("O menor número é: " + num1);

        }else if ( num2 < num1 ){

            System.out.println("O menor número é: " + num2);

        }
    }
}
