import java.util.Scanner;

public class DoiUSDVND {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int RATE = 23500;
        System.out.println("Đổi USD => VND");

        System.out.print("Nhập USD: ");
        double usd = Double.parseDouble(sc.nextLine());

        double vnd = usd * RATE;
        System.out.println("VND = " + vnd);

        sc.close();
    }
}