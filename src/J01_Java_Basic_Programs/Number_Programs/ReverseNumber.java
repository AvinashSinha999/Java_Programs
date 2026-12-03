package J01_Java_Basic_Programs.Number_Programs;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        int lastDigit = 0;

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter the Number : ");
        int number = sc.nextInt();

        while (number > 0) {

            int reverseNumber = number % 10;

            // Check the OverFlow
            if (reverseNumber > Integer.MAX_VALUE / 10 || (reverseNumber == Integer.MAX_VALUE && lastDigit > 7)) {
                System.out.println(0);
                System.exit(0);
            }

            // Check the UnderFlow
            if (reverseNumber < Integer.MIN_VALUE / 10 || (reverseNumber == Integer.MIN_VALUE && lastDigit < -8)) {
                System.out.println(0);
                System.exit(0);
            }

            lastDigit = lastDigit * 10 + reverseNumber;
            number = number / 10;

        }

        System.out.println("\nReverse Number is : " + lastDigit);

    }
}