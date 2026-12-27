// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 3: Polymorphism (Staff Payroll)

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay(); // each object works out its own pay
        }
        return total;
    }

    // Overloading: same method name, different parameters
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // percent is a whole-number percentage, e.g. 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        // Pattern matching: if e is an HourlyEmployee, h is that object, already cast
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours", h.getName(), h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold goods worth GHS %.2f", c.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
