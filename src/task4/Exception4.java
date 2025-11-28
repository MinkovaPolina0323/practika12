package task4;

import java.util.Scanner;

public class Exception4 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            String intString = myScanner.next();
            int i = Integer.parseInt(intString);
            System.out.println("Результат: " + (2 / i));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: Введено не число!");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: Деление на ноль!");
        } finally {
            System.out.println("Блок finally выполнен всегда!");
            myScanner.close();
        }

        System.out.println("Программа завершена успешно");
    }

    public static void main(String[] args) {
        Exception4 ex = new Exception4();
        ex.exceptionDemo();
    }
}
