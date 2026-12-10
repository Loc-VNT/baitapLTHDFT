package baitap;

import java.util.Scanner;

public class PhepTinh {
 int x;
    int y;

    // Constructor nhận 2 tham số
    public PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Phương thức tính tổng
    public int tongHaiSo() {
        return x + y;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("nhap gia tri x: ");
        int x = sc.nextInt();
        System.out.print("nhap gia tri y: ");
        int y = sc.nextInt();

        PhepTinh pt = new PhepTinh(x, y);
        System.out.println("tong 2 so: " + pt.tongHaiSo());
    }
}
