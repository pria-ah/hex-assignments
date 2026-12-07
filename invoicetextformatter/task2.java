
public class task2 {

    public static void main(String[] args) {

        String invoiceNo = "INV101";
        String customer = "Priya";
        String item1 = "Laptop";
        String item2 = "Mouse";

        int quantity1 = 1;
        int quantity2 = 2;

        double price1 = 45000;
        double price2 = 500;

        double total1 = quantity1 * price1;
        double total2 = quantity2 * price2;

        double grandTotal = total1 + total2;

        // String.format()
        String formattedInvoice = String.format(
            "Invoice No: %s%nCustomer: %s%n",
            invoiceNo, customer
        );

        // Text Block
        String invoice = """
                ========================================
                         INVOICE
                ========================================
                Invoice No : %s
                Customer   : %s
                ----------------------------------------
                Item       Qty       Price       Total
                ----------------------------------------
                %-10s %-8d ₹%-10.2f ₹%.2f
                %-10s %-8d ₹%-10.2f ₹%.2f
                ----------------------------------------
                Grand Total: ₹%.2f
                ========================================
                """.formatted(
                    invoiceNo, customer,
                    item1, quantity1, price1, total1,
                    item2, quantity2, price2, total2,
                    grandTotal
                );

        System.out.println(formattedInvoice);
        System.out.println(invoice);
    }
}
