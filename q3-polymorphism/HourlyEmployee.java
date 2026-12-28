// Name: Samuel Adriel Papa Nii Tettey | Student ID: 22441358 | Question 3
public class HourlyEmployee extends Employee {
    private double hourlyRate, hoursWorked;
    public HourlyEmployee(String name, String id, double hourlyRate, double hoursWorked) {
        super(name, id, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    public double getHoursWorked() { return hoursWorked; }
    @Override public double calculatePay() {
        return Math.min(hoursWorked, 160) * hourlyRate +
            Math.max(0, hoursWorked - 160) * hourlyRate * 1.5;
    }
    @Override public String getRole() { return "Hourly"; }
}
