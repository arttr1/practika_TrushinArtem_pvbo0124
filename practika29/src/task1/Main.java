public class Main {
    public static void main(String[] args) {
        /*
           Пример ввода (из задания):
           5
           0 1 0 0 0
           1 0 1 1 0
           0 1 0 0 0
           0 1 0 0 0
           0 0 0 0 0
           
           Ожидаемый вывод: 3
        */
        System.out.println("Введите данные (количество городов, затем матрицу):");
        RoadCounter counter = new RoadCounter();
        counter.countRoads();
    }
}