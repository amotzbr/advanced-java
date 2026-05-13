

import java.util.Calendar;

// Employee.java - Employee abstract superclass
public abstract class Employee {
    private final String firstName;
    private final String lastName;
    private final String socialSecurityNumber;
    private final DateOfBirth birthday;

    // Constructor
    public Employee(String firstName, String lastName, String socialSecurityNumber, DateOfBirth birthday) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialSecurityNumber = socialSecurityNumber;
        this.birthday = birthday;

    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSocialSecurityNumber() {
        return socialSecurityNumber;
    }

    @Override
    public String toString() {
        return String.format("%s %s\nSocial Security Number: %s\nBirthday:%s\n",
                getFirstName(), getLastName(), getSocialSecurityNumber(), birthday.toString());
    }

    public boolean isBirthdayMonth() {
        int currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1;
        return birthday.getMonth() == currentMonth;


    }

    // Abstract method
    public abstract double earnings();
}






