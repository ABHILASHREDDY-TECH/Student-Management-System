package com.student;

import java.io.*;
import java.util.*;

public class FileUtil {

    private static final String FILE_NAME = "students.txt";

    // Save students to file
    public static void saveToFile(List<Student> list) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Student s : list) {
                pw.println(s.getId() + "," + s.getName() + "," +
                           s.getAge() + "," + s.getCourse());
            }

        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    // Load students from file
    public static List<Student> loadFromFile() {

        List<Student> list = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists())
            return list;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String course = data[3];

                list.add(new Student(id, age, name, course));
            }

        } catch (Exception e) {
            System.out.println("Error loading data.");
        }

        return list;
    }
}
