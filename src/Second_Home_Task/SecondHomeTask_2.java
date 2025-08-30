package Second_Home_Task;

import java.util.Scanner;

public class SecondHomeTask_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Веддите градусы");
        int degrees = scanner.nextInt();
        if (degrees > -5) {
            System.out.println("Warm");
        } else if (degrees > -20 && degrees <= -5) {
            System.out.println("Normal");
        } else if (-20 >= degrees) {
            System.out.println("Cold");
        }
        scanner.close();

    }
}
