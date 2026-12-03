class Number_swap {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        System.out.println("Before Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("\nAfter Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        int n = 16;
        if (n > 0 && (n & (n - 1)) == 0) {
            System.out.println("\n" + n + " is a power of 2");
        } else {
            System.out.println("\n" + n + " is not a power of 2");
        }
        int count = Integer.bitCount(n);
        System.out.println("Number of set bits: " + count);
        if ((n & 1) == 1) {
            System.out.println(n + " is Odd");
        } else {
            System.out.println(n + " is Even");
        }
        System.out.println("Left Shift: " + (n << 1));
        System.out.println("Right Shift: " + (n >> 1));
    }
}