import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        while (true) {
            try {
                System.out.print("Enter a number: ");
                n = Integer.parseInt(sc.nextLine());
                if (n <= 0) throw new IllegalArgumentException();
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập định dạng số hợp lệ");
                continue;
            } catch (IllegalArgumentException e) {
                System.out.println("Vui lòng nhập số nguyên dương");
                continue;
            }
            break;
        }
        if (isPrime(n)) {
            System.out.println(n + " is a prime number.");
        } else {
            System.out.println(n + " is not a prime number.");
        }
    }

    public static boolean isPrime(int a) {
        if (a == 1) {
            return false;
        }
        for (int i = 2; i < a / 2; i++) {
            if (a % i == 0) {
                return false;
            }
        }
        return true;
    }
}