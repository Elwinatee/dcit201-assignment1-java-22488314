// Name: Elwina Gmah | Student ID: 22488314 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Abena Osei", "ST-001", 4500.0);
        staff[1] = new HourlyEmployee("Yaw Mensah", "ST-002", 25.0, 170);
        staff[2] = new CommissionEmployee("Efua Dadzie", "ST-003", 2000.0, 15000.0, 0.10);
        staff[3] = new Intern("Kojo Antwi", "ST-004");

        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.println();
        System.out.println("Total Payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("10% Bonus for Abena: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("15% Bonus for Abena: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15.0)));
        System.out.println();

        for (int i = 0; i < staff.length; i++) {
            Payroll.describe(staff[i]);
        }
    }
}

