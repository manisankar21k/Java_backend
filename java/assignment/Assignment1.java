package SLA;

import java.util.Scanner;

public class Assignment1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks:");
        int marks = sc.nextInt();

        if (marks >= 40)
            System.out.println("Pass");
        else
            System.out.println("Fail");

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        if (num % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");

        sc.nextLine();
        System.out.println("Enter username:");
        String username = sc.nextLine();

        System.out.println("Enter password:");
        String password = sc.nextLine();

        if (username.equals("admin") && password.equals("1234"))
            System.out.println("Login Successful");
        else
            System.out.println("Invalid Credentials");

        System.out.println("Enter age:");
        int age = sc.nextInt();

        if (age < 13)
            System.out.println("Child");
        else if (age < 20)
            System.out.println("Teenager");
        else if (age < 60)
            System.out.println("Adult");
        else
            System.out.println("Senior Citizen");

        sc.nextLine();
        System.out.println("Enter password to check strength:");
        String pwd = sc.nextLine();

        if (pwd.length() < 8)
            System.out.println("Weak password");
        else
            System.out.println("Strong password");

        sc.close();
    }
}
