package baitap;

public class point {
    double x; // tung độ
    double y; // hoành độ

    // Constructor: khởi tạo giá trị ban đầu = 0
    public point() {
        x = 0;
        y = 0;
    }

    // Khởi gán: gán giá trị cho x, y thông qua tham số
    public void khoiGan(double x1, double y1) {
        x = x1;
        y = y1;
    }

    // Di chuyển: cộng thêm giá trị tham số vào vị trí hiện tại
    public void diChuyen(double dx, double dy) {
        x = x + dx;
        y = y + dy;
    }

    // Hiển thị: in tọa độ ra console
    public void hienThi() {
        System.out.println("toa do diem: (" + x + ", " + y + ")");
    }

    public static void main(String[] args) {
        point p = new point(); // constructor, x=0, y=0
        p.hienThi();

        p.khoiGan(3, 5); // gán giá trị mới
        p.hienThi();

        p.diChuyen(2, -1); // di chuyển thêm (2, -1)
        p.hienThi();
    }
}
