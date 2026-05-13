public class PieceWorker extends Employee{//Creating class to new employee PieceWorker
    int itemsProduct;
    double salaryPerItem;
    //PieceWorker constructor
    public PieceWorker(String firstName, String lastName, String socialSecurityNumber, DateOfBirth birthday,int itemsProduct,double salaryPerItem){
        super(firstName,lastName,socialSecurityNumber,birthday);
        setItemsProduct(itemsProduct);
        setSalaryPerItem(salaryPerItem);
    }

    @Override
    //Calculating earnings
    public double earnings() {
        double salary=getItemsProduct()*getSalaryPerItem();
        if (this.isBirthdayMonth()) {//If birthday put bonus and print a message
            System.out.printf("Happy birthday %s\nyou got a bonus of 200₪ in your salary\n", this.getFirstName());
            return salary + 200; //salary here is calculated for a month
        }
        return salary;
    }

    public void setItemsProduct(int itemsProduct) {
        this.itemsProduct = itemsProduct;
    }

    public void setSalaryPerItem(double salaryPerItem) {
        this.salaryPerItem = salaryPerItem;
    }

    public int getItemsProduct() {

        return  itemsProduct;
    }

    public double getSalaryPerItem() {
        return salaryPerItem;
    }

    @Override
    public String toString() {
        return String.format("\nPieceWorker: %sItems product:%d ; Salary per item:%,.2f",super.toString(),itemsProduct,salaryPerItem);
    }
}
