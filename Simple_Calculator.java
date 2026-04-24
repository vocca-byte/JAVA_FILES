import java.util.Scanner;
public class Simple_Calculator {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        double num1 = obj.nextDouble();
        System.out.println("Enter the second number: ");
        double num2 = obj.nextDouble();
        System.out.println("Enter the operator(+, -, *, /): ");
        char operator = obj.next().charAt(0);
        final double result;
        switch (operator) {
            case '+':
                result = (num1 + num2);
                break;
            case '-':
                result = (num1 - num2);
                break;
            case '*':
                result = (num1 * num2);
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Cannot divide by zero");
                    return;
                }
                else{
                    result = (num1 / num2);
                    break;
                }
            default:
                System.out.println("Invalid operator");
                return;
        }
        System.out.println("The result of the operation is: " + result);
    }
}