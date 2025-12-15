package co.istad.genericType;

import java.util.Scanner;

public class CalculatorMain {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Calculator<Double, Float> cal = new Calculator<>(24.0, 12.33F);

        do {
            System.out.print(">> Enter operator : ");
            String op = scanner.nextLine();

            double result = switch (op) {
                case "+" -> cal.getValue1() + cal.getValue2();
                case "-" -> cal.getValue1() - cal.getValue2();
                case "*" -> cal.getValue1() * cal.getValue2();
                case "/" -> cal.getValue1() / cal.getValue2();
                default -> throw new IllegalStateException();
            };

            System.out.println("-> Result = " + result);
            System.out.println();
        } while (true);

    }
}
