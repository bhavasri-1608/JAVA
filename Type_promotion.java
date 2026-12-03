class Type_promotion {
    public static void main(String[] args) {
        byte a = 10;
        byte b = 20;
        int sum = a + b;
        System.out.println("Byte Addition: " + sum);
        short x = 100;
        short y = 200;
        int result = x + y;
        System.out.println("Short Addition: " + result);
        char ch1 = 'A';
        char ch2 = 'B';
        int charSum = ch1 + ch2;
        System.out.println("Character Addition: " + charSum);
        int num = 10;
        double value = 5.5;
        double total = num + value;
        System.out.println("Integer and Double Addition: " + total);
        double price = 99.99;
        int newPrice = (int) price;
        System.out.println("After Type Casting: " + newPrice);
    }
}