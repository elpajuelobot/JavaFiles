import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {

            boolean first_time = true;

            while (true) {

                if (first_time) {
                    first_time = false;
                } else {
                    System.out.println("send 'exit' to exit or 'no' to continue");
                    String question = input.nextLine();

                    if (question.equals("exit")) {
                        break;
                    }
                }

                System.out.println("Introduce el primer número:");
                float number1 = input.nextFloat();

                System.out.println("Introduce el segundo número:");
                float number2 = input.nextFloat();

                input.nextLine(); 

                System.out.println("Cuenta a realizar:");
                String operacion = input.nextLine();

                switch (operacion) {
                    case "+" -> System.out.println(number1 + number2);
                    case "-" -> System.out.println(number1 - number2);
                    case "/" -> {
                        if (number2 != 0) {
                            float result1 = number1 / number2;
                            float result2 = number1 % number2;
                            System.out.println("cociente: " + result1 + " Resto: " + result2);
                        } else {
                            System.err.println("No tonto");
                        }
                    }
                    case "*" -> System.out.println(number1 * number2);
                    default -> System.err.println("Error");
                }
            }
        }
    }
}