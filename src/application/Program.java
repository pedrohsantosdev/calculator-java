package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre com os números e a operação que deseja calcular: ");
        System.out.print("Primeiro número: ");
        double num1 = sc.nextDouble();
        System.out.print("Segundo número: ");
        double num2 = sc.nextDouble();
        System.out.println("Entre com a operação que deseja efetuar: (+, -, *, /)");
        char operador = sc.next().charAt(0);
        double result = 0;

        switch (operador) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if(num2 == 0) {
                    System.out.println("Erro: divisão por zero");
                    return;
                }
                result = num1 / num2;
                break;

            default:
                System.out.println("Operação inválida!");
                return;
        }

        System.out.println(String.format("%.2f", num1) + " " + operador + " " + String.format("%.2f", num2) + " = " + String.format("%.2f", result));

        sc.close();
    }
}
