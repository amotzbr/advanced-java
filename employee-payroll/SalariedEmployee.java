//  SalariedEmployee class
public class SalariedEmployee extends Employee {
    private double weeklySalary;

    //constructor
    public SalariedEmployee(String firstName, String lastName, String socialSecurityNumber, DateOfBirth birthday, double weeklySalary) {
        super(firstName, lastName, socialSecurityNumber, birthday);
        setWeeklySalary(weeklySalary);
    }

    //set salary
    public void setWeeklySalary(double weeklySalary) {
        if (weeklySalary < 0.0) {
            throw new IllegalArgumentException("Weekly salary must be >= 0.0");
        }
        this.weeklySalary = weeklySalary;
    }

    //get salary
    public double getWeeklySalary() {
        return weeklySalary;
    }

    @Override
    public double earnings() {
        double salary=getWeeklySalary();
        if(this.isBirthdayMonth()) {
            System.out.printf("Happy birthday %s\nyou got a bonus of 200₪ in your salary\n", this.getFirstName());
            return salary*4+200;//salary for aweek -birthday bonus =50*4
        }
        return salary*4;
    }

    @Override
    public String toString() {
        return String.format("\nSalaried Employee: %sWeekly Salary: $%,.2f", super.toString(), getWeeklySalary());
    }
}

