import java.util.Scanner;

public class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Пустой конструктор для создания при вводе
    public Student() {}

    public String getName() { return name; }

    public void readAttributes() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя студента: ");
        this.name = scanner.nextLine();
        System.out.print("Введите возраст: ");
        if (scanner.hasNextInt()) {
            this.age = scanner.nextInt();
        }
        // scanner.close() не вызываем, чтобы не закрыть System.in
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}
