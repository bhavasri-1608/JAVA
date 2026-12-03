class Overflow_detector {
    public static void main(String[] args) {
        int a = 100;
        int b = 200;
        try {
            int sum = Math.addExact(a, b);
            System.out.println("Sum: " + sum);
        } catch (ArithmeticException e) {
            System.out.println("Addition Overflow!");
        }
        try {
            int product = Math.multiplyExact(a, b);
            System.out.println("Product: " + product);
        } catch (ArithmeticException e) {
            System.out.println("Multiplication Overflow!");
        }
        int number = 150;
        byte result = (byte) number;
        if (number > Byte.MAX_VALUE || number < Byte.MIN_VALUE) {
            System.out.println("Byte Overflow!");
        } else {
            System.out.println("Byte Value: " + result);
        }
    }
}