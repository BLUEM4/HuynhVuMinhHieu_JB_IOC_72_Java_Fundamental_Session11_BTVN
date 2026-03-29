public class PaymentSystem {
    public static void main(String[] args) {
        Payment[] list = {
                new CashPayment(500000),
                new CreditCardPayment(1200000),
                new EWalletPayment(250000)
        };

        System.out.println("=== XỬ LÝ GIAO DỊCH ===");

        for (Payment p : list) {
            p.pay();
            if (p instanceof Refundable) {
                ((Refundable) p).refund();
            } else {
                System.out.println("-> Hình thức này không hỗ trợ hoàn tiền trực tuyến.");
            }
            System.out.println("-----------------------");
        }
    }
}