class PartTimeEmployee extends Employee {
    private int workingHour;
    private double ratePerHour;

    public PartTimeEmployee(int id, String name, int workingHour, double ratePerHour) {
        super(id, name);
        this.workingHour = workingHour;
        this.ratePerHour = ratePerHour;
    }

    @Override
    double calculateSalary() {
        return workingHour * ratePerHour;
    }
}