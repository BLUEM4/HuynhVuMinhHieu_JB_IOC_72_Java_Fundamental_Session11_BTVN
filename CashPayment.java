class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.print(" Tiền mặt ");
        printAmount();
        System.out.println("Thanh toán thành công bằng tiền mặt tại quầy.");
    }
}