import java.util.*;

public class Avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Program for average of 3 number");
        System.out.println("Enter number 1");
        int val1= sc.nextInt();
        System.out.println("Enter number 2");
        int val2= sc.nextInt();
        System.out.println("Enter number 3");
        int val3= sc.nextInt();
        System.out.println("The average of 3 number is "+ (val1+val2+val3)/3);
        sc.close();

    }
}
