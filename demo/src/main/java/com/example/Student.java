package baitap;

import java.util.Scanner;

public class Student {
 String ten;
    double diemToan;
    double diemHoa;

    // Constructor nhận 3 tham số
    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    // Phương thức tính điểm trung bình
    public double tinhDiemTrungBinh() {
        return (diemToan + diemHoa) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("nhap ten: ");
        String ten = sc.nextLine();

        System.out.print("nhap diem toan: ");
        double diemToan = sc.nextDouble();

        System.out.print("nhap diem hoa: ");
        double diemHoa = sc.nextDouble();

        Student sv = new Student(ten, diemToan, diemHoa);

        System.out.println("diem trung binh cua " + sv.ten + " la: " + sv.tinhDiemTrungBinh());
    }
}
