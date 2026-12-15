package utility;

import java.io.*;
import java.util.*;

public class FileManager {

    private static File getFile(String fileName) {
        File file = new File(fileName);
        try {
            if (!file.exists()) {
                file.createNewFile();;
            }
        } catch (IOException e) {
            throw new RuntimeException("File creation failed: " + e.getMessage());
        }
        return file;
    }

    public static ArrayList<String> readData(String fileName) {
        ArrayList<String> data = new ArrayList<>();

        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(getFile(fileName)));
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.equals("")) {
                    data.add(line);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("File reading failed.");

        } finally {
            try {
                if (br != null) {
                    br.close();
                }

            } catch (IOException e) {
                System.out.println("File closing failed.");
            }
        }
        return data;
    }

    public static void saveData(String fileName, String line) {
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(new FileWriter(getFile(fileName), true));
            pw.println(line);
        } catch (IOException e) {
            throw new RuntimeException("File saving failed.");
        } finally {
            if (pw != null) {
                pw.close();
            }
        }
    }

    public static void writeAll(String fileName, ArrayList<String> data) {
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(new FileWriter(getFile(fileName)));
            for (int i = 0; i < data.size(); i++) {
                pw.println(data.get(i));
            }
        } catch (IOException e) {
            throw new RuntimeException("File saving failed.");
        } finally {
            if (pw != null) {
                pw.close();
            }
        }
    }

}
