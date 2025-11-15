public class JohnsonTrotterGenerator {
    private int n;
    private int[] a;      // Массив чисел (сама перестановка)
    private boolean[] dir; // Массив направлений: false = LEFT, true = RIGHT

    public JohnsonTrotterGenerator(int n) {
        this.n = n;
        this.a = new int[n];
        this.dir = new boolean[n];

        // Инициализация: 1..N и все смотрят влево
        for (int i = 0; i < n; i++) {
            a[i] = i + 1;
            dir[i] = false; // false означает "влево"
        }
    }

    // Основной метод генерации
    public void generate() {
        // 1. Выводим самую первую перестановку
        printPermutation(1);

        int count = 1;
        while (true) {
            // 2. Ищем самый большой мобильный элемент
            int mobileIdx = getLargestMobileIndex();

            // Если мобильных элементов нет — алгоритм завершен
            if (mobileIdx == -1) {
                break;
            }

            int mobileVal = a[mobileIdx];

            // 3. Меняем мобильный элемент с соседом, на которого он смотрит
            // Если направление влево (false), меняем с (i-1)
            // Если направление вправо (true), меняем с (i+1)
            int swapTarget = dir[mobileIdx] ? mobileIdx + 1 : mobileIdx - 1;

            swap(mobileIdx, swapTarget);

            // Т.к. мы поменяли местами элементы в массивах a и dir,
            // индекс нашего мобильного элемента изменился на swapTarget.
            // Но нам нужно развернуть стрелки для всех элементов БОЛЬШЕ mobileVal.
            // Проходим по всему массиву и ищем их.
            for (int i = 0; i < n; i++) {
                if (a[i] > mobileVal) {
                    dir[i] = !dir[i]; // Инвертируем направление
                }
            }

            count++;
            printPermutation(count);
        }
    }

    // Поиск индекса максимального мобильного элемента
    private int getLargestMobileIndex() {
        int maxMobile = -1;
        int maxMobileIdx = -1;

        for (int i = 0; i < n; i++) {
            boolean isMobile = false;

            // Проверка, если смотрит влево
            if (!dir[i]) { // ВЛЕВО
                if (i > 0 && a[i] > a[i - 1]) {
                    isMobile = true;
                }
            } 
            // Проверка, если смотрит вправо
            else { // ВПРАВО
                if (i < n - 1 && a[i] > a[i + 1]) {
                    isMobile = true;
                }
            }

            if (isMobile) {
                if (a[i] > maxMobile) {
                    maxMobile = a[i];
                    maxMobileIdx = i;
                }
            }
        }
        return maxMobileIdx;
    }

    private void swap(int i, int j) {
        // Меняем местами значения
        int tempA = a[i];
        a[i] = a[j];
        a[j] = tempA;

        // Меняем местами и их направления, так как направление "привязано" к числу
        boolean tempDir = dir[i];
        dir[i] = dir[j];
        dir[j] = tempDir;
    }

    private void printPermutation(int count) {
        System.out.print(count + ": ");
        for (int val : a) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}