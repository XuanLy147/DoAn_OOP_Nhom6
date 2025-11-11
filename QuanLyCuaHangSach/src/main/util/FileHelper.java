package main.util;

import java.io.*;
import java.util.*;

public class FileHelper {
    // Ghi file
    public static <T> void ghiFile(String filePath, List<T> list) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (T item : list) {
                bw.write(item.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    // Đọc file
    public static List<String> docFile(String filePath) {
        List<String> lines = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while((line = br.readLine()) != null) {
                lines.add(line);
            }
        }
        catch(IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
        return lines;
    }
}