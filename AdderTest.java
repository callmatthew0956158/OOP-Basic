import java.util.Scanner;
public class AdderTest {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Adder a = new Adder();

        System.out.print("Enter first number: ");
        int n1 = input.nextInt();

        System.out.print("Enter second number: ");
        int n2 = input.nextInt();
        a.setNum1(n1);
        a.setNum2(n2);

        System.out.println("Sum = " + a.getAdd());
        input.close();
    }
}
