import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Task1 {
    public static void main(String[] args) throws IOException {
        // Пример input.txt -> 15, 4, 3, 5, 10
        List<String> file = Files.readAllLines(Paths.get("input.txt"));
        String input = file.get(0);
        String[] str = input.split(" ");
        int first = ((Integer.parseInt(str[0]) / Integer.parseInt(str[1])));
        if((Integer.parseInt(str[0]) % Integer.parseInt(str[1])) != 0) {
            first++;
        }
        first *= Integer.parseInt(str[2]);
        int second = ((Integer.parseInt(str[0]) / Integer.parseInt(str[3])));
        if((Integer.parseInt(str[0]) % Integer.parseInt(str[3])) != 0) {
            second++;
        }
        second *= Integer.parseInt(str[4]);
        System.out.println(first >= second ? second : first);
    }
}