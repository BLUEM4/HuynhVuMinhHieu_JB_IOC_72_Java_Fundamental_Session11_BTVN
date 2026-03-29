public class EmployeeManagement {
    public static void main(String[] args) {
        Employee[] list = {
                new FullTimeEmployee(101, "Nguyễn Văn An", 15000000),
                new PartTimeEmployee(102, "Trần Thị Bình", 80, 50000),
                new FullTimeEmployee(103, "Lê Văn Cường", 20000000)
        };

        System.out.println("======= DANH SÁCH BẢNG LƯƠNG =======");

        for (Employee e : list) {
            e.showInfo();
            double salary = e.calculateSalary();
            System.out.printf("- Lương chính: %,.0f VND\n", salary);

            if (e instanceof BonusEligible) {
                double bonus = ((BonusEligible) e).calculateBonus();
                System.out.printf("- Tiền thưởng: %,.0f VND\n", bonus);
                System.out.printf("=> Tổng nhận: %,.0f VND\n", (salary + bonus));
            } else {
                System.out.println("- Thưởng: Không có");
            }
            System.out.println("------------------------------------");
        }
    }
}