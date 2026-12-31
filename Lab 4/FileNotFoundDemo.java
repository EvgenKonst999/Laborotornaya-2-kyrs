import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

// Собственное исключение
class CustomFileNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    public CustomFileNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class FileNotFoundDemo {

    public static void readFile(String fileName)
            throws CustomFileNotFoundException, IOException {

        try (BufferedReader reader = new BufferedReader(
                new FileReader(fileName, StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            throw new CustomFileNotFoundException(
                    "Не удалось открыть файл: " + fileName, e);
        }
    }

    // Запись исключения в текстовый файл
    public static void logException(Exception e) {
        String log = LocalDateTime.now() + " | " +
                e.getClass().getSimpleName() + " | " +
                e.getMessage() + System.lineSeparator();

        try {
            Files.writeString(Path.of("exceptions.txt"), log,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);

            System.out.println("Исключение записано в exceptions.txt.");

        } catch (IOException logError) {
            System.out.println("Ошибка записи журнала: "
                    + logError.getMessage());
        }
    }

    public static void checkFile(String fileName) {
        System.out.println("Чтение файла: " + fileName);

        try {
            readFile(fileName);

        } catch (CustomFileNotFoundException | IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
            logException(e);
        }
    }

    public static void main(String[] args) {
        // Чтение существующего файла
        checkFile("source.txt");

        // Попытка чтения отсутствующего файла
        checkFile("missing_file.txt");
    }
}
