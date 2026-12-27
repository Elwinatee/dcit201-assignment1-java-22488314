// Name: Elwina Gmah | Student ID: 22488314 | Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double sum = 0.0;
        for (int i = 0; i < staff.length; i++) {
            sum = sum + staff[i].calculatePay();
        }
        return sum;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static void describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            System.out.println(h.getName() + " worked " + h.getHoursWorked() + " hours.");
        } else if (e instanceof CommissionEmployee c) {
            System.out.println(c.getName() + " sold goods worth GHS " + String.format("%.2f", c.getSalesTotal()) + ".");
        } else {
            System.out.println(e.getName() + " is on a fixed amount.");
        }
    }
}

