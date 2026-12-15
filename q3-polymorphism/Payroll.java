// Name: Robert Mensah | ID: 22454304 | Q3

import java.util.Locale;

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }
        if (employee instanceof CommissionEmployee commission) {
            return String.format(Locale.US, "%s sold GHS %.2f.",
                    commission.getName(), commission.getSalesTotal());
        }
        return employee.getName() + " is on a fixed amount.";
    }
}
