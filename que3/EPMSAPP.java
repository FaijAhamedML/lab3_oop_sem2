package que3;
import java.util.Scanner;
public class EPMSAPP {
    static void main(String[] args) {
    Scanner get= new Scanner(System.in);

        System.out.print("Enter employee ID: ");
        get.nextInt();
        System.out.print("Enter Employee Name: ");
        get.nextLine();
        System.out.print("Enter Basic Salary: ");
        get.nextDouble();
        System.out.println("Enter Performance Rating (1-5): ");
        get.nextInt();
    }
}
