public class ArrayAverage {

    public static double calculateAverage(String[] arr, int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(
                    "Массив должен содержать элементы.");
        }

        double sum = 0;

        for (int i = 0; i < count; i++) {
            sum += Integer.parseInt(arr[i]);
        }

        return sum / count;
    }

    public static void testAverage(String[] arr, int count) {
        try {
            double average = calculateAverage(arr, count);
            System.out.println("Среднее арифметическое: " + average);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: выход за границы массива.");

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: элемент массива не является числом.");

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String[] arr = {"1", "2", "3", "4", "5"};

        // Корректные данные
        testAverage(arr, arr.length);

        // Выход за границы массива
        testAverage(arr, 6);

        // Некорректные данные
        String[] invalid = {"1", "abc", "3"};
        testAverage(invalid, invalid.length);
    }
}
