import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Task3 {
    public static void main(String[] args) throws IOException {
        List<String> list = Files.readAllLines(Paths.get("input.txt"));
        List<Integer> listN = new ArrayList<>();
        List<Integer> listM = new ArrayList<>();
        for(int i = 0; i < list.get(1).split(" ").length; ++i) {
            listN.add(Integer.parseInt(list.get(1).split(" ")[i]));
        }
        for(int i = 0; i < list.get(3).split(" ").length; ++i) {
            listM.add(Integer.parseInt(list.get(3).split(" ")[i]));
        }
        listN.sort(Collections.reverseOrder());
        listM.sort(Collections.reverseOrder());
        int can = 0;
        for (int i = 0; i < listN.size(); i++) {
            for(int i1 = 0; i1 < listM.size(); i1++) {
                if(listN.get(i) > listM.get(i1)) {
                    can++;
                    listN.remove(i);
                    listN.add(i, -1);
                    listM.remove(i1);
                    listM.add(i, -1);
                }
            }
        }
    }
}
