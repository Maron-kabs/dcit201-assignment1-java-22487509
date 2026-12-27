// Name: Maron Kabukuor Amenyah
// Student ID: 22487509
// Question: 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double pay;
        if (hoursWorked <= 160) {
            pay = hoursWorked * hourlyRate;
        } else {
            double extraHours = hoursWorked - 160;
            pay = (160 * hourlyRate) + (extraHours * hourlyRate * 1.5);
        }
        return pay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}