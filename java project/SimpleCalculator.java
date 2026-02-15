import java.util.Scanner;

// Operation interface
interface Operation {
    double calculate(double a, double b);
}

// Concrete operation classes
class Addition implements Operation {
    public double calculate(double a, double b) {
        return a + b;
    }
}

class Subtraction implements Operation {
    @Override
    public double calculate(double a, double b) {
        return a - b;
    }
}

class Multiplication implements Operation {
    @Override
    public double calculate(double a, double b) {
        return a * b;
    }
}

class Division implements Operation {
    @Override
    public double calculate(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }
}

// Calculator class
class Calculator {
    public double performOperation(Operation op, double a, double b) {
        return op.calculate(a, b);
    }
}

// Main class
public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("=== Simple Calculator using OOP ===");
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.println("Choose operation (+, -, *, /): ");
        char choice = sc.next().charAt(0);

        Operation op;
        switch (choice) {
            case '+': op = new Addition(); break;
            case '-': op = new Subtraction(); break;
            case '*': op = new Multiplication(); break;
            case '/': op = new Division(); break;
            default: 
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        double result = calc.performOperation(op, num1, num2);
        System.out.println("Result: " + result);

        sc.close();
    }
}
