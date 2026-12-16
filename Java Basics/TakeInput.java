import java.util.*;

public class TakeInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String input = sc.next();
        // System.out.println(input);

        String name = sc.nextLine();
        System.out.println(name);

        int num =sc.nextInt();
        float val=sc.nextFloat();

        System.out.println(num + " & " + val);

        sc.close();
    }
}
