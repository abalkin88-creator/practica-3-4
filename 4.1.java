import java.math.BigInteger;
import java.util.Scanner;

// Практическая работа 4.1. Задания 4, 7 и 14.
// Класс без public позволяет сохранить исходник под именем 4.1.java.
class Practice4_1 {

    // Задание 4. Количество k-значных чисел с суммой цифр s.
    public static BigInteger countNumbers(int k, int s, boolean first) {
        if (s < 0 || s > 9L * k) {
            return BigInteger.ZERO;
        }
        if (k == 0) {
            return s == 0 ? BigInteger.ONE : BigInteger.ZERO;
        }

        BigInteger count = BigInteger.ZERO;
        int start = first ? 1 : 0;
        for (int digit = start; digit <= 9; digit++) {
            count = count.add(countNumbers(k - 1, s - digit, false));
        }
        return count;
    }

    // Задание 7. Простые множители по неубыванию с учетом кратности.
    // Перебор делителей: до O(sqrt(n)) времени.
    // Количество рекурсивных вызовов: O(log(n)).
    public static void printFactors(long n) {
        if (n == 1) {
            return;
        }

        long divisor = 2;
        while (divisor <= n / divisor && n % divisor != 0) {
            divisor = divisor == 2 ? 3 : divisor + 2;
        }

        if (divisor > n / divisor) {
            System.out.println(n);
            return;
        }

        System.out.println(divisor);
        printFactors(n / divisor);
    }

    // Задание 14. Вывод цифр слева направо.
    // Только рекурсия и целочисленная арифметика.
    public static void printDigits(long n) {
        if (n >= 10) {
            printDigits(n / 10);
        }
        System.out.println(n % 10);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Практическая работа 4.1");
        System.out.println("4 — Заданная сумма цифр");
        System.out.println("7 — Разложение на простые множители");
        System.out.println("14 — Цифры числа слева направо");
        System.out.print("Выберите номер задания: ");
        int task = in.nextInt();

        switch (task) {
            case 4: {
                System.out.print("Введите количество цифр k и сумму s: ");
                int k = in.nextInt();
                int s = in.nextInt();
                if (k <= 0 || s < 0) {
                    System.out.println("Некорректные данные");
                    return;
                }
                System.out.println("Количество чисел: " + countNumbers(k, s, true));
                break;
            }
            case 7: {
                System.out.print("Введите натуральное число больше 1: ");
                long n = in.nextLong();
                if (n <= 1) {
                    System.out.println("Число должно быть больше 1");
                    return;
                }
                System.out.println("Простые множители:");
                printFactors(n);
                break;
            }
            case 14: {
                System.out.print("Введите натуральное число: ");
                long n = in.nextLong();
                if (n <= 0) {
                    System.out.println("Число должно быть натуральным");
                    return;
                }
                System.out.println("Цифры слева направо:");
                printDigits(n);
                break;
            }
            default:
                System.out.println("Нет такого задания. Выберите 4, 7 или 14.");
        }
    }
}
