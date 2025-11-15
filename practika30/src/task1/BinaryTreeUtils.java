import java.util.PriorityQueue;

class Node {
    int data;
    Node left, right;

    public Node(int item) {
        data = item;
        left = right = null;
    }
}

public class BinaryTreeUtils {

    // --- Визуализация дерева ---
    
    // Публичный метод для вызова
    public void printTree(Node node) {
        System.out.println("Структура дерева (повернуто на 90 градусов влево):");
        printTreeRec(node, 0);
        System.out.println("----------------------------------------------");
    }

    // Рекурсивный метод печати (обратный in-order: сначала правое, потом корень, потом левое)
    private void printTreeRec(Node node, int level) {
        if (node == null) return;

        // 1. Идем в правое поддерево (оно будет сверху)
        printTreeRec(node.right, level + 1);

        // 2. Печатаем текущий узел с отступом
        // Отступ = 4 пробела * уровень вложенности
        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }
        System.out.println(node.data);

        // 3. Идем в левое поддерево (оно будет снизу)
        printTreeRec(node.left, level + 1);
    }

    // --- Остальные методы (без изменений) ---

    public int height(Node node) {
        if (node == null) return 0;
        int h1 = height(node.left);
        int h2 = height(node.right);
        return Math.max(h1, h2) + 1;
    }

    public int getSize(Node node) {
        if (node == null) return 0;
        return getSize(node.left) + 1 + getSize(node.right);
    }

    public void reverse(Node node) {
        if (node == null) return;
        Node temp = node.left;
        node.left = node.right;
        node.right = temp;
        reverse(node.left);
        reverse(node.right);
    }

    public boolean lookup(Node node, int target) {
        if (node == null) return false;
        if (target == node.data) return true;
        return lookup(node.left, target) || lookup(node.right, target);
    }

    private int getWidth(Node root, int level) {
        if (root == null) return 0;
        if (level == 1) return 1;
        else if (level > 1)
            return getWidth(root.left, level - 1) + getWidth(root.right, level - 1);
        return 0;
    }

    public int getMaxWidth(Node root) {
        int maxWidth = 0;
        int h = height(root);
        for (int i = 1; i <= h; i++) {
            int width = getWidth(root, i);
            if (width > maxWidth) maxWidth = width;
        }
        return maxWidth;
    }

    // --- Хаффман ---
    static class HuffmanNode implements Comparable<HuffmanNode> {
        char c;
        int frequency;
        HuffmanNode left, right;

        HuffmanNode(char c, int frequency) {
            this.c = c;
            this.frequency = frequency;
        }

        HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
            this.c = '-';
            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }

        @Override
        public int compareTo(HuffmanNode o) {
            return this.frequency - o.frequency;
        }
    }

    public static void runHuffman(char[] charArray, int[] charfreq) {
        PriorityQueue<HuffmanNode> q = new PriorityQueue<>();
        for (int i = 0; i < charArray.length; i++) {
            q.add(new HuffmanNode(charArray[i], charfreq[i]));
        }
        while (q.size() > 1) {
            HuffmanNode x = q.poll();
            HuffmanNode y = q.poll();
            HuffmanNode f = new HuffmanNode(x.frequency + y.frequency, x, y);
            q.add(f);
        }
        HuffmanNode root = q.peek();
        System.out.println("Коды символов:");
        printCode(root, "");
    }

    private static void printCode(HuffmanNode root, String s) {
        if (root.left == null && root.right == null && Character.isLetter(root.c)) {
            System.out.println(root.c + ":" + s);
            return;
        }
        if (root.left != null) printCode(root.left, s + "0");
        if (root.right != null) printCode(root.right, s + "1");
    }
}