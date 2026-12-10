import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.InputMismatchException;

class Student {
    private String name;
    private int age;
    private String group;

    public Student(String name, int age, String group) {
        this.name = name;
        this.age = age;
        this.group = group;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int getAge() {
        return age;
    }

    public String toString() {
        return "Имя: " + getName() + ", Возраст " + getAge() + ", Группа " + getGroup();
    }
}

public class gg {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        HashMap<String, Student> studentsMap = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        // ЗАГРУЗКА файла йоу
        try {
            File file = new File("students.txt");
            if (file.exists()) {
                Scanner scanner2 = new Scanner(file);
                while (scanner2.hasNextLine()) {
                    String text = scanner2.nextLine();
                    String[] parts = text.split(",");
                    int age = Integer.parseInt(parts[1]);
                    Student s = new Student(parts[0], age, parts[2]);
                    students.add(s);
                    studentsMap.put(parts[0], s);
                }
                scanner2.close();
            }
        } catch (Exception e) {
            System.out.println("Файл не найден начнем когда нибудь хехехе");
        }

        while (isRunning) {
            System.out.println("1. Добавить студента: ");
            System.out.println("2. Показать студентов: ");
            System.out.println("3. Выход: ");
            System.out.println("4. Найти студента по имени.");
            System.out.println("Выбери действие: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 3) {
                System.out.println("Пока-пока!");
                try {
                    FileWriter writer = new FileWriter("students.txt");
                    for (int i = 0; i < students.size(); i++) {
                        Student s = students.get(i);
                        writer.write(s.getName() + "," + s.getAge() + "," + s.getGroup() + "\n");
                    }
                    writer.close();
                } catch (Exception e) {
                    System.out.println("Ошибка сохранения");
                }
                isRunning = false;

            } else if (choice == 1) {
                System.out.println("Напишите имя студента!");
                String name = scanner.nextLine();
                int age = 0;
                try {
                    System.out.println("Напишите Возраст!");
                    age = scanner.nextInt();
                    scanner.nextLine();
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка введите заново.");
                    scanner.nextLine();
                    continue;
                }
                System.out.println("Напишите группу студента: ");
                String group = scanner.nextLine();
                Student newStudent = new Student(name, age, group);
                students.add(newStudent);
                studentsMap.put(name, newStudent);
                System.out.println("Студент добавлен!");

            } else if (choice == 2) {
                System.out.println("---Список Студентов---");
                if (students.size() == 0) {
                    System.out.println("Список студентов пуст!");
                } else {
                    for (int i = 0; i < students.size(); i++) {
                        System.out.println((i + 1) + "." + students.get(i));
                    }
                }
            } else if (choice == 4) {
                System.out.println("Введите имя студента которого хотите найти");
                String searchname = scanner.nextLine();

                if (studentsMap.containsKey(searchname)) {
                    System.out.println("Найден: " + studentsMap.get(searchname));
                } else {
                    System.out.println("Студент с таким именем не найден.");
                }

            } else {
                System.out.println("Ошибка! Введи цифры: 1, 2, 3 или 4");
            }
        }

        scanner.close();
// код писал IsrafilAsadov192
    }
}