package practica3_4;
import java.util.Scanner;

public class Lab4_2 {
    //Задание 1
    public void exceptionDemo1() {
        System.out.println(2 / 0);
    }

    public void exceptionDemo2() {
        System.out.println(2.0 / 0.0);
    }

    public void exceptionDemo3() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }

    //Задание 2
    public void exceptionDemo4() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();
        int i = Integer.parseInt(intString);
        System.out.println(2 / i);
    }

    public void exceptionDemo5() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: not an integer");
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }

    //Задание 3
    public void exceptionDemo6() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (Exception e) {
            System.out.println("Exception caught: " + e);
        }
    }

    //Задание 4
    public void exceptionDemo7() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: not an integer");
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        } finally {
            System.out.println("Finally block executed");
        }
    }

    //Задание 5
    public void getDetails1(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        System.out.println("data for " + key);
    }

    public void getDetails2(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            System.out.println("data for " + key);
        } catch (NullPointerException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    //Задание 6
    public void printMessage6(String key) {
        try {
            String message = getDetails6(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Caught in printMessage: " + e.getMessage());
        }
    }

    public String getDetails6(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    //Задание 7
    public void getKey7() throws Exception {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter key: ");
        String key = myScanner.next();
        printDetails7(key);
    }

    public void printDetails7(String key) throws Exception {
        try {
            String message = getDetails7(key);
            System.out.println(message);
        } catch (Exception e) {
            throw e;
        }
    }

    private String getDetails7(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    //Задание 8
    public void getKey8() {
        Scanner myScanner = new Scanner(System.in);
        boolean success = false;
        while (!success) {
            try {
                System.out.print("Enter key (empty string to cause error): ");
                String key = myScanner.next();
                printDetails8(key);
                success = true;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + ". Try again.");
            }
        }
    }

    public void printDetails8(String key) throws Exception {
        String message = getDetails8(key);
        System.out.println(message);
    }

    private String getDetails8(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        Lab4_2 app = new Lab4_2();

        System.out.println("Задание 1.1");
        try {
            app.exceptionDemo1();
        } catch (ArithmeticException e) {
            System.out.println("Поймано: " + e);
        }

        System.out.println("\nЗадание 1.2");
        app.exceptionDemo2();

        System.out.println("\nЗадание 1.3");
        app.exceptionDemo3();

        System.out.println("\nЗадание 2");
        app.exceptionDemo5();

        System.out.println("\nЗадание 3");
        app.exceptionDemo6();

        System.out.println("\nЗадание 4");
        app.exceptionDemo7();

        System.out.println("\nЗадание 5");
        app.getDetails2(null);

        System.out.println("\nЗадание 6");
        app.printMessage6(null);

        System.out.println("\nЗадание 7");
        try {
            app.getKey7();
        } catch (Exception e) {
            System.out.println("Поймано в main: " + e.getMessage());
        }

        System.out.println("\nЗадание 8");
        app.getKey8();
    }
}
