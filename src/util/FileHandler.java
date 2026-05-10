package util;

import java.io.*;
import java.util.*;

public class FileHandler {

    public static List<String> readFile(String path) throws IOException {
        List<String> data = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        while ((line = br.readLine()) != null) {
            data.add(line);
        }
        br.close();
        return data;
    }

    public static void writeFile(String path, String data) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(path, true));
        bw.write(data);
        bw.newLine();
        bw.close();
    }
}