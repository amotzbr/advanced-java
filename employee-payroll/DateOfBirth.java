
//New class DateOfBirth represent birthday of employee
public class DateOfBirth {
    //variables
    private final int day;
    private final int month;
    private final int year;
    final int THIS_YEAR = 2025;
    final int MONTH_LIMIT = 13;
    final int DAY_LIMIT = 32;

    //constructor +minimal checking the date value 1<=day<=31 1<=month<=12 1850<=year<=2024
    public DateOfBirth(int day, int month, int year) {
        if (day > 0 && day < DAY_LIMIT && month > 0 && month < MONTH_LIMIT && year > 1850 && year < THIS_YEAR) {
            //If valus are valid bulid birthday
            this.day = day;
            this.year = year;
            this.month = month;
        } else {//Error message
            throw new IllegalArgumentException("INVALID DATE - day value must be between 1-31 month:1-12 year:1850-2024");
        }
    }

    //gets functions
    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", getDay(), getMonth(), getYear());
    }
}



