import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n--- МЕНЮ (Односвязный список) ---");
            System.out.println("1. Добавить студента");
            System.out.println("2. Удалить студента по имени");
            System.out.println("3. Показать всех");
            System.out.println("4. Очистить список");
            System.out.println("5. Проверить на пустоту");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    Student s = new Student();
                    s.readAttributes();
                    list.add(s);
                    break;
                case "2":
                    System.out.print("Введите имя для удаления: ");
                    String name = scanner.nextLine();
                    list.remove(name);
                    break;
                case "3":
                    list.printList();
                    break;
                case "4":
                    list.clear();
                    break;
                case "5":
                    System.out.println("Пуст ли список? " + list.isEmpty());
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Неверный ввод.");
            }
        }
    }
}