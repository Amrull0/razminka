import java.util.Scanner;
public class Main {

//Повторное сложение
    public static int multiplyAddition(int a, int b) {
        int result = 0;
        int sign = ((a < 0) ^ (b < 0)) ? -1 : 1;
        a = Math.abs(a);
        b = Math.abs(b);
        for (int i = 0; i < b; i++) {
            result += a;
        }
        return sign * result;
    }

    //Рекурсия
    public static int multiplyRecursive(int a, int b) {
        if (b == 0) return 0;
        if (b > 0) return a + multiplyRecursive(a, b - 1);
        return -multiplyRecursive(a, -b);
    }

    //Логарифмы и экспоненты
    public static int multiplyLogExp(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (a < 0 && b < 0) a = -a;
        else if (a < 0 || b < 0) return -multiplyLogExp(Math.abs(a), Math.abs(b));

        double result = Math.exp(Math.log(a) + Math.log(b));
        return (int)Math.round(result);
    }

    //Сдвиги
    public static int multiplyShifts(int a, int b) {
        int result = 0;
        int sign = ((a < 0) ^ (b < 0)) ? -1 : 1;
        a = Math.abs(a);
        b = Math.abs(b);
        for (int i = 0; i < 32; i++) {
            if ((b & (1 << i)) != 0) {
                result += (a << i);
            }
        }
        return sign * result;
    }
    //Деление по полам
    public static int multiplyDivideAndConquer(int a, int b) {
        if (b == 0) return 0;
        if (b < 0) return -multiplyDivideAndConquer(a, -b);

        int half = multiplyDivideAndConquer(a, b >> 1);
        if ((b & 1) == 0) {
            return half + half;
        } else {
            return half + half + a;
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите два числа: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Выберите метод умножения:");
        System.out.println("1 - Повторное сложение");
        System.out.println("2 - Рекурсия");
        System.out.println("3 - Логарифмы и экспоненты");
        System.out.println("4 - Сдвиги");
        System.out.println("5 - Деление по полам");

        int choice = sc.nextInt();
        int result = 0;

        switch (choice) {
            case 1:
                result = multiplyAddition(a, b);
                break;
            case 2:
                result = multiplyRecursive(a, b);
                break;
            case 3:
                result = multiplyLogExp(a, b);
                break;
            case 4:
                result = multiplyShifts(a, b);
                break;
            case 5:
                result = multiplyDivideAndConquer(a, b);
                break;
            default:
                System.out.println("Неверный выбор метода!");
                return;
        }
        System.out.println("Результат: " + result);
    }
}
