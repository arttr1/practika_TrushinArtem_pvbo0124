import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите N (количество элементов): ");
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            
            System.out.println("Генерация перестановок алгоритмом Джонсона-Троттера:");
            JohnsonTrotterGenerator gen = new JohnsonTrotterGenerator(n);
            gen.generate();
        } else {
            System.out.println("Ошибка: введите целое число.");
        }
        
        scanner.close();
    }
}