package p1;

public class BusinessSystem
{
    public static void main(String[] args)
    {
        Employee[] employees = new Employee[3];

        employees[0] = new Manager(1, "Ahmed", 10000, 9000);
        employees[1] = new SalesPerson(2, "Mahmoud", 8000, 5000);
        employees[2] = new Intern(3, "Muhamed", 3000);

        for (Employee emp : employees)
        {
            emp.displayInfo();
            System.out.println("Final Salary: " + emp.calculateSalary());
            System.out.println("-------------------");
        }


    }

}
