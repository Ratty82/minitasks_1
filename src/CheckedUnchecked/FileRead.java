package CheckedUnchecked;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

//Checked vs Unchecked | Напишите метод FileUtils.readText(Path p) –он бросает IOException (checked). Вызовите его из main, отловите и выведите сообщение. |
public class FileRead {

    public static List<String> readText(Path p) throws IOException {
        return Files.readAllLines(p, StandardCharsets.UTF_8);
    }

    public static void main() throws IOException {
        try{
            readText(Path.of("data/input.txt"));

        } catch (IOException e) {
            System.out.println("Ошибка, путь к файлу недосупен: " + e.getMessage());;
        }

    }
}
