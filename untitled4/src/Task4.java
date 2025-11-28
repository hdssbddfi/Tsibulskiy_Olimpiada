import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task4 {
    public static void main(String[] args) throws IOException {
        List<String> list = Files.readAllLines(Paths.get("input.txt"));
        String s = list.get(0);
        String n = list.get(0).split(" ")[1];
        boolean canComplete = false;
        List<Integer> cabs = new ArrayList<>();
        for(int i = 1; i < list.size(); ++i) {
            int bk = Integer.parseInt(list.get(i));
            int ak = Integer.parseInt(list.get(i).split(" ")[1]);
            if (Integer.parseInt(s) < bk) {
                canComplete = true;
                if(ak + bk > (Integer.parseInt(s) - ak))

                    cabs.add(i);
            }
        }
        if(canComplete) {

        } else {
            System.out.println(-1);
        }
    }
}
