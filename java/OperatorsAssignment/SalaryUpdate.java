package OperatorsAssignment;

class SalaryUpdate
{
    public static void main(String[] args)
    {
        double salary = 30000;

        salary += 5000;   // increment
        salary -= 2000;   // deduction
        salary *= 2;      // bonus
        salary /= 2;      // tax adjustment

        System.out.println("Final Salary: " + salary);
    }
}
