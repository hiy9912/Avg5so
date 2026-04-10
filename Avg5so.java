import java.util.Scanner;

public class Avg5so {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int COUNT = 5;
        int sum = 0;

        System.out.println("Tính trung bình năm số nhập");

        for (int i = 1; i <= COUNT; i++) {
            System.out.print("Vui lòng nhập số thứ " + i + ": ");
            int number = sc.nextInt();
            sum += number;
        }

        double average = (double) sum / COUNT;
        System.out.println("Trung bình của năm số nhập là: " + average);
        sc.close();
    }
}