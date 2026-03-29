abstract class Employee {
    protected int id;
    protected String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Phương thức trừu tượng để mỗi loại NV tự tính lương
    abstract double calculateSalary();

    void showInfo() {
        System.out.println("ID: " + id + "Tên: " + name);
    }
}