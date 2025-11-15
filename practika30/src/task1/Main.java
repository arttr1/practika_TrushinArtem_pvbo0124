public class Main {
    public static void main(String[] args) {
        BinaryTreeUtils utils = new BinaryTreeUtils();

        // 1. Создаем дерево
        /*
                1
               / \
              2   3
             / \
            4   5
        */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        System.out.println("--- 1. Исходное дерево ---");
        utils.printTree(root); // ВИЗУАЛИЗАЦИЯ

        // Тест метрик
        System.out.println("Высота: " + utils.height(root));
        System.out.println("Узлов: " + utils.getSize(root));
        System.out.println("Ширина: " + utils.getMaxWidth(root));

        // Тест поиска
        System.out.println("Найдено ли 5? " + utils.lookup(root, 5));
        
        // Тест разворота
        System.out.println("\n--- 2. Разворот дерева (Reverse) ---");
        utils.reverse(root);
        
        // Печатаем дерево снова, чтобы увидеть изменения глазами
        utils.printTree(root); 
        /*
           Теперь 3 должно быть слева (внизу в консоли),
           а 2 справа (вверху в консоли), и дети 4, 5 тоже поменяются местами.
        */

        System.out.println("\n--- 3. Хаффман ---");
        char[] charArray = { 'a', 'b', 'c', 'd', 'e' };
        int[] charfreq = { 12, 4, 15, 8, 25 };
        BinaryTreeUtils.runHuffman(charArray, charfreq);
    }
}