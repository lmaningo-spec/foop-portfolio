import java.util.Scanner;

public class Maningo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of days: ");
        int days = sc.nextInt();
        int total = 0;

        for (int day = 1; day <= days; day++) {
            System.out.print("Bottles collected on day " + day + ": ");
            int bottles = sc.nextInt();
            total += bottles;
        }

        double average = (double) total / days;

        System.out.println("Total bottles: " + total);
        System.out.printf("Average per day: %.2f%n", average);

        sc.close();
    }
}
