// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 3: Polymorphism (Staff Payroll) - test program

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Osei", "S001", 4500),
            new HourlyEmployee("Kwame Asante", "H001", 20, 170),
            new CommissionEmployee("Efua Darko", "C001", 2000, 30000, 0.05),
            new Intern("Yaw Owusu", "I001")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e); // calls toString()
        }

        System.out.println("\n--- Total payroll ---");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
