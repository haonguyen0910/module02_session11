package bai2;

public class Main {
    public static void main(String[] args) {

        Payment[] payments = new Payment[3];

        payments[0] = new CashPayment(100);
        payments[1] = new CreditCardPayment(200);
        payments[2] = new EWalletPayment(300);

        for (Payment p : payments) {
            p.pay();

            // kiểm tra có hỗ trợ hoàn tiền không
            if (p instanceof Refundable) {
                ((Refundable) p).refund();
            }

            System.out.println("-------------------");
        }
    }
}