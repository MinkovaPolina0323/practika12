package task1;

public class Exception1Double {
    public void exceptionDemo() {
        // Демонстрация деления double на ноль
        System.out.println("Деление double: " + (2.0 / 0.0));

        // Обработка исключения с try-catch
        try {
            System.out.println("Деление int: " + (2 / 0));
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }

    public static void main(String[] args) {
        Exception1Double ex = new Exception1Double();
        ex.exceptionDemo();
    }
}
