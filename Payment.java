abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    abstract void pay();

    void printAmount() {
        System.out.println("Số tiền giao dịch: " + amount + " VND");
    }
}