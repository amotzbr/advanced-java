
// HourlyEmployee.java - HourlyEmployee class
public class HourlyEmployee extends Employee {
    private double wage;
    private double hours;

    public HourlyEmployee(String firstName, String lastName, String socialSecurityNumber, DateOfBirth birthday, double wage, double hours) {
        super(firstName, lastName, socialSecurityNumber, birthday);
        setWage(wage);
        setHours(hours);
    }

    public void setWage(double wage) {
        if (wage < 0.0) {
            throw new IllegalArgumentException("Hourly wage must be >= 0.0");
        }
        this.wage = wage;
    }

    public double getWage() {
        return wage;
    }

    public void setHours(double hours) {
        if (hours < 0.0 || hours > 168.0) {
            throw new IllegalArgumentException("Hours worked must be >= 0.0 and <= 168.0");
        }
        this.hours = hours;
    }

    public double getHours() {
        return hours;
    }

    @Override
    public double earnings() {
        double salary = (getHours() <= 40) ? getWage() * getHours() : (40 * getWage() + (getHours() - 40) * getWage() * 1.5);
        if (this.isBirthdayMonth()) {//If birthday put bonus and print a message
            System.out.printf("Happy birthday %s\nyou got a bonus of 200₪ in your salary\n", this.getFirstName());
            return salary + 200; //salary here is calculated for a month
        }
        return salary;
    }


    @Override
    public String toString() {
        return String.format("\nHourly Employee: %sHourly Wage: $%,.2f; Hours Worked: %,.2f", super.toString(), getWage(), getHours());
    }
}

