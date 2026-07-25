import interfaces.CalculatorInterface;

public class Exercise01_LambdaExpressions {
    public static void main(String[] args) {
        CalculatorInterface calculator = (a, b) -> a * b;
        int result = calculator.multiply(5, 3);
        System.out.println("Result: " + result);
    }
}
