package bai3;

public class Main {
    public static void main(String[] args) {

        Employee[] employees = new Employee[3];

        employees[0] = new FullTimeEmployee(1, "Hao", 1000);
        employees[1] = new PartTimeEmployee(2, "Nam", 50, 10);
        employees[2] = new FullTimeEmployee(3, "Linh", 1500);

        for (Employee emp : employees) {
            emp.showInfo();

            double salary = emp.calculateSalary();
            System.out.println("Salary: " + salary);

            // kiểm tra có thưởng không
            if (emp instanceof BonusEligible) {
                BonusEligible b = (BonusEligible) emp;
                System.out.println("Bonus: " + b.calculateBonus());
            }

            System.out.println("-------------------");
        }
    }
}
