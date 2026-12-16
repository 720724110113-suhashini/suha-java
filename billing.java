
class Billing {

    // Convert rupees into paise
    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long rupee = Long.parseLong(parts[0]);
        long paise = 0;

        if (parts.length > 1) {
            String decimal = parts[1];

            if (decimal.length() == 1) {
                decimal = decimal + "0";
            }

            paise = Long.parseLong(decimal);
        }

        return rupee * 100 + paise;
    }

    // Apply discount
    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    // Add GST
    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    // Convert paise into rupees format
    static String format(long paise) {
        return "Rs. " + (paise / 100) + "."
                + String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("0.1 + 0.2 = "
                + format(a + b));

        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        long discount = applyDiscount(total, 12);

        long finalBill = addGst(discount, 18);

        System.out.println("Original Total: " + format(total));
        System.out.println("After Discount: " + format(discount));
        System.out.println("Final Bill: " + format(finalBill));
    }
}
