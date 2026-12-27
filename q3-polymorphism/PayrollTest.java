// Name: Esther Donkor
// Student ID: 23437411
// Question: 3

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] employees = {
            new Employee("Esther Donkor", "EMP001", 5000),
            new HourlyEmployee("Ama Mensah", "EMP002", 30, 180),
            new CommissionEmployee("John Mensah", "EMP003", 2000, 10000, 0.05),
            new Intern("Kwame Asare", "EMP004")
        };

        System.out.println("EMPLOYEE PAYROLL");
        System.out.println("----------------");

        for (Employee employee : employees) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.println();
        }

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(employees));

        System.out.printf("10%% Bonus for Esther: GHS %.2f%n",
                Payroll.calculateBonus(employees[0]));

        System.out.printf("15%% Bonus for Esther: GHS %.2f%n",
                Payroll.calculateBonus(employees[0], 15));
    }
}