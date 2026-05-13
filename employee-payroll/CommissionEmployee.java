
// CommissionEmployee.java - CommissionEmployee class
public class CommissionEmployee extends Employee {
    private double grossSales;
    private double commissionRate;

    public CommissionEmployee(String firstName, String lastName, String socialSecurityNumber, DateOfBirth birthday, double grossSales, double commissionRate) {
        super(firstName, lastName, socialSecurityNumber, birthday);
        setGrossSales(grossSales);
        setCommissionRate(commissionRate);
    }

    public void setGrossSales(double grossSales) {
        if (grossSales < 0.0) {
            throw new IllegalArgumentException("Gross sales must be >= 0.0");
        }
        this.grossSales = grossSales;
    }

    public double getGrossSales() {
        return grossSales;
    }

    public void setCommissionRate(double commissionRate) {
        if (commissionRate <= 0.0 || commissionRate >= 1.0) {
            throw new IllegalArgumentException("Commission rate must be > 0.0 and < 1.0");
        }
        this.commissionRate = commissionRate;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public double earnings() {
        double salary = getCommissionRate() * getGrossSales();
        if (this.isBirthdayMonth()) {
            System.out.printf("Happy birthday %s\nyou got a bonus of 200₪ in your salary\n", this.getFirstName());
            return salary + 200;//salary calculated for a month
        }
        return salary;
    }


    @Override
    public String toString() {
        return String.format("\nCommission Employee: %sGross Sales: $%,.2f; Commission Rate: %.2f",
                super.toString(), getGrossSales(), getCommissionRate());
    }
}

