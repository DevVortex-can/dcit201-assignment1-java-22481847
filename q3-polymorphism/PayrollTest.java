
// Student: Frank Atsu Zuh
// Student ID: 22481847
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

                new Employee("Kwame", "EMP001", 5000),

                new HourlyEmployee("Ama", "EMP002", 25, 180),

                new CommissionEmployee("John", "EMP003",
                        2000, 10000, 0.05),

                new Intern("Akosua", "EMP004")
        };

        System.out.println("===== STAFF PAYROLL SYSTEM =====");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("Default Bonus (10%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom Bonus (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
