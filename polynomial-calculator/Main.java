import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Polynom poly1 = Polynom.readPolynomFromUser(scanner, "first");//Creating first polynom
        Polynom poly2 = Polynom.readPolynomFromUser(scanner, "second");//Creating second polynom
        System.out.println("First polynom: " + poly1); //printing polynom 1
        System.out.println("second polynom: " + poly2);//printing polynom 2
        System.out.println("This is the new polynom after using plus fucntion : " + poly1.plus(poly2));//plus function
        System.out.println("This is the new polynom after using minus fucntion : " + poly1.minus(poly2));//minus function
        System.out.println("This is the first polynom after using derivative fucntion : " + poly1.derivative());//derivative function polynom 1
        System.out.println("This is the second polynom after using derivative fucntion : " + poly2.derivative());//derivative function polynom 2
        System.out.println("This is the check if both polynoms are equals : " + poly1.equals(poly2));//polynoms are equal?

    }


}


