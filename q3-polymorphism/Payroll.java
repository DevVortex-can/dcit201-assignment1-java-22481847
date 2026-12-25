
// Student: Frank Atsu Zuh
// Student ID: 22481847
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Default bonus: 10%
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Custom percentage bonus
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Describe employee using pattern matching
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal());
        }

        return e.getName() + " is on a fixed amount.";
    }
}
