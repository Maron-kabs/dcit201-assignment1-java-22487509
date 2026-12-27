// Name: Maron Kabukuor Amenyah
// Student ID: 22487509
// Question: 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4000),
            new HourlyEmployee("Kofi Boateng", "H001", 20, 170),
            new CommissionEmployee("Esi Owusu", "C001", 2000, 10000, 0.05),
            new Intern("Yaw Asante", "I001")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus for %s (10%%): GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus for %s (15%%): GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}