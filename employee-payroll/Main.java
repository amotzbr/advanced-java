/*Main class please notice that I used ₪ and $ as the same */
public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[5];//Creating array of employees
        employees[0] = new HourlyEmployee("roei", "cohen", "301010052", new DateOfBirth(12, 4, 1987), 50, 40);
        employees[1] = new CommissionEmployee("yoni", "baruch", "401010052", new DateOfBirth(12, 5, 2000), 10000, 0.1);
        employees[2] = new BasePlusCommissionEmployee("dan", "manor", "501010052", new DateOfBirth(12, 4, 1987), 15000, 0.15, 2000);
        employees[3] = new SalariedEmployee("haim", "perez", "601010052", new DateOfBirth(12, 4, 1987), 2000);
        employees[4] = new PieceWorker("shani", "perez", "891010052", new DateOfBirth(12, 4, 1987), 2000, 9.5);

        for (int i = 0; i < employees.length; i++) {
            System.out.println(employees[i]);//Using to string()of employee type
            System.out.println("earnings: " + employees[i].earnings());//Using to earnings()of employee type


        }

    }
}