package task3;

import java.util.Scanner;

public class Exception3 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            String intString = myScanner.next();
            int i = Integer.parseInt(intString);
            System.out.println("Результат: " + (2 / i));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка формата числа: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Арифметическая ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Общее исключение: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        } finally {
            myScanner.close();
            System.out.println("Блок finally выполнен");
        }
    }

    public static void main(String[] args) {
        Exception3 ex = new Exception3();

        // Тестируем разные сценарии
        System.out.println("=== Тест 1: Ввод числа ===");
        // ex.exceptionDemo(); // Раскомментировать для ручного ввода числа

        System.out.println("\n=== Тест 2: Ввод текста (NumberFormatException) ===");
        // ex.exceptionDemo(); // Раскомментировать для ручного ввода текста

        System.out.println("\n=== Тест 3: Ввод нуля (ArithmeticException) ===");
        // ex.exceptionDemo(); // Раскомментировать для ручного ввода нуля
    }
}