package baitap;

import java.util.Scanner;

public class Employee {
 String hoTen;
    String cccd;

    // Constructor
    public Employee(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    // Phương thức nhập
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("nhap can cuoc cong dan: ");
        cccd = sc.nextLine();
    }

    // Phương thức xuất
    public void xuat() {
        System.out.println("ho ten: " + hoTen);
        System.out.println("can cuoc cong dan: " + cccd);
    }

    public static void main(String[] args) {
        Employee nv1 = new Employee("Nguyen Van A", "079123456789"); // dùng constructor
        nv1.xuat();

        System.out.println("---");

        Employee nv2 = new Employee("", ""); // tạo rỗng rồi nhập sau
        nv2.nhap();
        nv2.xuat();
    }
}

