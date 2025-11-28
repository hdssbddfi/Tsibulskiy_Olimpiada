import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Task2 {
    public static void main(String[] args) throws IOException {
        // Пример input.txt -> ABC\nACC\nABD (\n - новая строка)
        List<String> list = Files.readAllLines(Paths.get("input.txt"));
        System.out.println(getMaxValueCharAtIndex(list, 0) + getMaxValueCharAtIndex(list, 1) + getMaxValueCharAtIndex(list, 2));
    }
    public static String getMaxValueCharAtIndex(List<String> list, int index) {
        int maxChar = 0;
        String finalChar = "";
        for (String s : list) {
            int i = Character.getNumericValue(s.charAt(index));
            if(i >= maxChar) {
                maxChar = i;
                finalChar = s.charAt(index) + "";
            }
        }
        return finalChar;
    }
}
