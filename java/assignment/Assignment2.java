package SLA;

import java.util.Scanner;

public class Assignment2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // 1. ATM PIN Retry System (while)
        int correctPin = 1234;
        int pin;

        while (true)
        {
            System.out.println("Enter ATM PIN:");
            pin = sc.nextInt();

            if (pin == correctPin)
            {
                System.out.println("PIN Accepted");
                break;
            }
            else
            {
                System.out.println("Wrong PIN");
            }
        }

        // 2. Password Validation Loop (while)
        sc.nextLine();
        String password;

        while (true)
        {
            System.out.println("Enter password:");
            password = sc.nextLine();

            if (password.length() < 8)
            {
                System.out.println("Password too short");
            }
            else
            {
                System.out.println("Password accepted");
                break;
            }
        }

        // 3. Menu-Driven Program (do-while)
        int choice;
        int a, b;

        do
        {
            System.out.println("1. Add");
            System.out.println("2. Sub");
            System.out.println("3. Exit");
            choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.println("Enter two numbers:");
                    a = sc.nextInt();
                    b = sc.nextInt();
                    System.out.println("Sum = " + (a + b));
                    break;

                case 2:
                    System.out.println("Enter two numbers:");
                    a = sc.nextInt();
                    b = sc.nextInt();
                    System.out.println("Sub = " + (a - b));
                    break;

                case 3:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
        while (choice != 3);

        // 4. Read Input Until User Says "No"
        sc.nextLine();
        String opt;

        do
        {
            System.out.println("Do you want to continue? (y/n)");
            opt = sc.nextLine();
        }
        while (opt.equalsIgnoreCase("y"));

        // 5. Validate Mobile Number Length
        String mobile;

        do
        {
            System.out.println("Enter 10-digit mobile number:");
            mobile = sc.nextLine();
        }
        while (mobile.length() != 10);

        System.out.println("Valid mobile number");

        sc.close();
    }
}
