package com.unbroke.utility;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FOLDER = "data/";

    public static void saveData(String fileName, String data) {

        try {
            File folder = new File(FOLDER);
            folder.mkdirs();

            FileWriter fw = new FileWriter(FOLDER + fileName, true);

            fw.write(data + "\n");
            fw.close();

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static ArrayList<String> readData(String fileName) {

        ArrayList<String> list = new ArrayList<>();

        try {
            File file = new File(FOLDER + fileName);

            if (!file.exists()) {
                return list;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {
                list.add(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading data: " + e.getMessage());
        }

        return list;
    }

    public static void writeAll(String fileName, ArrayList<String> data) {

        try {
            File folder = new File(FOLDER);
            folder.mkdirs();

            FileWriter fw = new FileWriter(FOLDER + fileName, false);

            for (String line : data) {
                fw.write(line + "\n");
            }

            fw.close();

        } catch (IOException e) {
            System.out.println("Error updating file: " + e.getMessage());
        }
    }
}
