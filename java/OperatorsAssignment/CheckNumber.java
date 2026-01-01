package OperatorsAssignment;

import java.util.Scanner;

class CheckNumber
{
    public static void main(String[] args)
    {
        Scanner Scan = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = Scan.nextInt();

        if (num > 0)
        {
            System.out.println("Positive number");
        }
        else if (num < 0)
        {
            System.out.println("Negative number");
        }
        else
        {
            System.out.println("Zero");
        }
    }
}
