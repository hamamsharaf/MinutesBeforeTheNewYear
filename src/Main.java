import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int h = scanner.nextInt(); // الساعة
            int m = scanner.nextInt(); // الدقائق

            int totalMinutes = 24 * 60;
            int currentMinutes = h * 60 + m;
            int remainingMinutes = totalMinutes - currentMinutes;

            System.out.println(remainingMinutes);
        }

        scanner.close();
    }
}