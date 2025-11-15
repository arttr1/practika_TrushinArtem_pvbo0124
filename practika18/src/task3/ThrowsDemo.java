import java.util.Scanner;

public class ThrowsDemo {
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        boolean validKey = false;
        while (!validKey) {
            try {
                System.out.print("Enter Key: ");
                String key = myScanner.next();
                printDetails(key);
                validKey = true;
            } catch (Exception e) {
                System.out.println("Exception caught: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
        myScanner.close();
    }

    public void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            throw e;
        }
    }

    private String getDetails(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }
}