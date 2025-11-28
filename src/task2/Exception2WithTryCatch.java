package task2;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Exception2WithTryCatch {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            String intString = myScanner.next();
            int i = Integer.parseInt(intString);
            System.out.println("Результат: " + (2 / i));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: Введено не число! (" + e.getMessage() + ")");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: Деление на ноль! (" + e.getMessage() + ")");
        } finally {
            myScanner.close();
        }
    }

    public static void main(String[] args) {
        Exception2WithTryCatch ex = new Exception2WithTryCatch();
        ex.exceptionDemo();
    }
}
