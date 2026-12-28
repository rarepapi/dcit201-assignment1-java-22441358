// Name: Samuel Adriel Papa Nii Tettey | Student ID: 22441358 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama", "E01", 3000),
            new HourlyEmployee("Kojo", "E02", 20, 170),
            new CommissionEmployee("Esi", "E03", 2000, 10000, 0.05),
            new Intern("Yaw", "E04")
        };
        for (Employee e : staff) System.out.println(e);
        System.out.println("Total: " + Payroll.totalPayroll(staff));
        System.out.println("Default bonus: " + Payroll.calculateBonus(staff[0]));
        System.out.println("Custom bonus: " + Payroll.calculateBonus(staff[0], 0.15));
        for (Employee e : staff) System.out.println(e.getName() + ": " + Payroll.describe(e));
    }
}
