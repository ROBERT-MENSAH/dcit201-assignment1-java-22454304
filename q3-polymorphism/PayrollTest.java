// Name: Robert Mensah | ID: 22454304 | Q3

import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 5000.0),
            new HourlyEmployee("Kwame Osei", "EMP002", 25.0, 170),
            new CommissionEmployee("Yaa Boateng", "EMP003", 3000.0, 40000.0, 0.05),
            new Intern("Esi Addo", "EMP004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf(Locale.US, "Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "10%% bonus for Kwame: GHS %.2f%n",
                Payroll.calculateBonus(staff[1]));
        System.out.printf(Locale.US, "15%% bonus for Kwame: GHS %.2f%n",
                Payroll.calculateBonus(staff[1], 15));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
