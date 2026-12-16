import java.util.*;

public class Circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Program for calculating area of circle");
        System.out.println("enter the radius of circle");
        float rad = sc.nextFloat();
        double area = 3.14 * rad*rad;
        System.out.println("The area of circle is " + area);
        sc.close();
    }
}