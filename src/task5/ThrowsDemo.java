package task5;

public class ThrowsDemo {
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        System.out.println("Ключ получен: " + key);
    }

    public void getDetailsWithTryCatch(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            System.out.println("Ключ получен: " + key);
        } catch (NullPointerException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();

        // Тест без обработки
        System.out.println("=== Без обработки ===");
        try {
            demo.getDetails(null);
        } catch (NullPointerException e) {
            System.out.println("Исключение в main: " + e.getMessage());
        }

        // Тест с обработкой
        System.out.println("\n=== С обработкой ===");
        demo.getDetailsWithTryCatch(null);
        demo.getDetailsWithTryCatch("validKey");
    }
}
