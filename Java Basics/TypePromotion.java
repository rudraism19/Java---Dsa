public class TypePromotion {
    public static void main(String[] args) {
        char a ='a';
        char b ='b';
        System.out.println((int)a);
        System.out.println((int)b);
        System.out.println(a);
        System.out.println(a*b);
        System.out.println(b-a);

        short q= 'q';
        char r='r';
        byte s =25;
        byte sum =(byte)(q+r+s);
        System.out.println(sum);


        int one = 25;
        float two= 24.5f;
        double dub = 33.76; 
        long ln =22;
        double all = one+two+dub+ln;
        int total = (int)(one+two+dub+ln);
        System.out.println(all);
        System.out.println(total);

        // byte first = 5;
        // byte pro = first*2; //?wrong way to type promotion

        byte first = 5;
        byte pro = (byte)(first*2);
        System.out.println(pro);
    }
}
