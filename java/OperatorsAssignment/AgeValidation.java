package OperatorsAssignment;
import java.util.Scanner;

class AgeValidation
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age:");
        int age = sc.nextInt();

        if (age >= 18 && age <= 60)
        {
            System.out.println("Age is valid");
        }
        else
        {
            System.out.println("Age is not valid");
        }
    }
}
