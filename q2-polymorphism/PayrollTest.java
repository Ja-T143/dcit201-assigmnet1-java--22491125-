
public class PayrollTest {
    public static class HourlyEmployee extends Employee {
        public HourlyEmployee(String name, String id, double hourlyRate, double hoursWorked) {
            super(name, id, hourlyRate * hoursWorked);
        }
    }

    public static class Intern extends Employee {
        public Intern(String name, String id) {
            super(name, id, 0.0);
        }
    }

    public static class Payroll {
        public static double totalPayroll(Employee[] staff) {
            double total = 0.0;
            for (Employee employee : staff) {
                total += employeeSalary(employee);
            }
            return total;
        }

        public static double calculateBonus(Employee employee) {
            return calculateBonus(employee, 10.0);
        }

        public static double calculateBonus(Employee employee, double percentage) {
            return employeeSalary(employee) * percentage / 100.0;
        }

        public static String describe(Employee employee) {
            return employee.getClass().getSimpleName() + " | " + employee;
        }

        private static double employeeSalary(Employee employee) {
            try {
                java.lang.reflect.Method method = employee.getClass().getMethod("getSalary");
                return ((Number) method.invoke(employee)).doubleValue();
            } catch (Exception exception) {
                return 0.0;
            }
        }
    }

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 3500.0),
            new HourlyEmployee("Kofi Boateng", "H002", 15.0, 180.0),
            new CommissionEmployee("Esi Owusu", "C003", 2000.0, 50000.0, 0.05),
            new Intern("Yaw Asante", "I004")
        };

        System.out.println("=== Staff ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        String string = "%nTotal payroll: GHS %.2f%n";
        System.out.printf(string, Payroll.totalPayroll(staff));

        System.out.printf("%nBonus for Ama (default 10%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus for Ama (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n=== Describe ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}