package Second_Home_Task;

import java.util.Scanner;

public class SecondHomeTask_5 {
    public static void main(String[] args) {
        Scanner scanner5 = new Scanner(System.in);
        System.out.println("Введите целое пололжительное число:");
        int number5 = scanner5.nextInt();
        if (number5 < 0) {
            System.out.println("Введите положительное число: ");
        } else {
            int sum5 = 0;
            for (int i = 1; i <= number5; i++) {
                sum5 += i;
            }
            System.out.println("Сумма всех чисел от 1 до " + " " +  number5 + " = " + sum5);
        }

    }
}
