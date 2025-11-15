public class Exception1 {
    public void exceptionDemo() {
        try {
            System.out.println(2 / 0); 
            
            // System.out.println(2.0 / 0.0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }

    // Добавлен метод main для запуска
    public static void main(String[] args) {
        Exception1 exception1 = new Exception1();
        exception1.exceptionDemo();
    }
}