import java.util.Scanner;

public class XacdinhM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double d;

        System.out.println("Xác định đọa độ điểm M");

        System.out.print("Vui lòng nhập tọa độ x của tâm đường tròn: ");
        double xC = Double.parseDouble(sc.nextLine());
        System.out.print("Vui lòng nhập tọa độ y của tâm đường tròn:: ");
        double yC = Double.parseDouble(sc.nextLine());

        System.out.print("Vui lòng nhập bán kính đường tròn: ");
        double r = Double.parseDouble(sc.nextLine());

        System.out.print("Vui lòng nhập tọa độ x của điểm M: ");
        double xM = Double.parseDouble(sc.nextLine());
        System.out.print("Vui lòng nhập tọa độ y của điểm M: ");
        double yM = Double.parseDouble(sc.nextLine());

        d = Math.sqrt(Math.pow(xM - xC, 2) + Math.pow(yM - yC, 2));

        if (d < r) {
            System.out.println("Điểm M nằm trong đường tròn.");
        } else if (d == r) {
            System.out.println("Điểm M nằm trên đường tròn.");
        } else {
            System.out.println("Điểm M nằm ngoài đường tròn.");
        }

        sc.close();
    }
}