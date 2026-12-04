package chapter1;

public class PrimitivesLesson {
    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        byte b =1;
        float f = 3.14F;
        double d = 5.1D;
        long i = 56l;
        int mil = 1_000_000;
        // ❌ _1000000
        // ❌ 1000000_
        double mil2 = 1_000_200.089_21;
        // ❌ 3_.14
         // ❌ 3._14

         int binary = 0B101;
         int hexa = 0x1a;
         int octal = 013;
         System.out.println(octal);
    }
}