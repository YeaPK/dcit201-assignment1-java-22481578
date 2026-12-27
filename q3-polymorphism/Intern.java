// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 3: Polymorphism (Staff Payroll)

public class Intern extends Employee {

    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    // calculatePay() is inherited: it returns the stipend passed to super

    @Override
    public String getRole() {
        return "Intern";
    }
}
