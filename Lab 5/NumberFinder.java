import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.regex.PatternSyntaxException;

public class NumberFinder {
    public static void main(String[] args) {
        String text = "В магазине 12 товаров. Цена 19.99, скидка 5%, температура -3.5.";

        try {
            if (text == null || text.trim().isEmpty()) {
                throw new IllegalArgumentException("Текст отсутствует.");
            }

            Pattern pattern = Pattern.compile("[-+]?\\d+(?:[.,]\\d+)?");
            Matcher matcher = pattern.matcher(text);
            boolean found = false;

            System.out.println("Найденные числа:");

            while (matcher.find()) {
                System.out.println(matcher.group());
                found = true;
            }

            if (!found) {
                System.out.println("Числа не найдены.");
            }

        } catch (PatternSyntaxException e) {
            System.out.println("Ошибка регулярного выражения: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}