class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.print("Thẻ tín dụng ");
        printAmount();
    }

    @Override
    public void refund() {
        System.out.println("Đang hoàn tiền về số thẻ đã đăng ký...");
    }
}

class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.print("Ví điện tử ");
        printAmount();
    }

    @Override
    public void refund() {
        System.out.println(" Đang hoàn tiền về ví điện tử qua API...");
    }
}