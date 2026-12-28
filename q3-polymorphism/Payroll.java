// Name: Samuel Adriel Papa Nii Tettey | Student ID: 22441358 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) total += e.calculatePay();
        return total;
    }
    public static double calculateBonus(Employee e) { return calculateBonus(e, 0.10); }
    public static double calculateBonus(Employee e, double percent) { return e.calculatePay() * percent; }
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) return hourly.getHoursWorked() + " hours worked";
        if (e instanceof CommissionEmployee commission) return "GHS " + commission.getSalesTotal() + " sold";
        return "On a fixed amount";
    }
}
