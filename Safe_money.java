import java.util.Scanner;
class Safe_money {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount in rupees: ");
        String amount = sc.nextLine();
        long paise = Math.round(Double.parseDouble(amount) * 100);
        double discount = paise * 0.10;
        double gst = (paise - discount) * 0.18;
        long finalAmount = Math.round(paise - discount + gst);
        System.out.println("Original Amount: " + paise + " paise");
        System.out.println("Discount: " + Math.round(discount) + " paise");
        System.out.println("GST: " + Math.round(gst) + " paise");
        System.out.println("Final Amount: " + finalAmount + " paise");
        sc.close();
    }
}