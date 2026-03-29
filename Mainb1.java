public class Mainb1 {
    public static void main(String[] args) {
        // Tạo mảng danh sách các hình
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle("HCN 01", 5, 10);
        shapes[1] = new Circle("Hình Tròn 01", 7);

        // Duyệt mảng và thực thi các phương thức
        for (Shape s : shapes) {
            s.displayInfo();
            System.out.printf("Diện tích: %.2f\n", s.getArea());
            System.out.printf("Chu vi: %.2f\n", s.getPerimeter());

            // Kiểm tra nếu object có thực thi Drawable thì mới gọi draw()
            if (s instanceof Drawable) {
                ((Drawable) s).draw();
            }
        }
    }
}