package baitap;

import java.util.Scanner;

public class sanpham {
String tenSP;
double dongia;
double giamgia;
 public double thueNhapKhau() {
        return dongia * 0.1;
    }
    void xuat(){
        System.out.println("ten san pham: " + tenSP);
        System.out.println("dong gia: " + dongia);
        System.out.println("giam gia: " + giamgia);
        System.out.println("thue nhap khau: " + thueNhapKhau());
    }
    void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap ten san pham: ");
        tenSP = sc.nextLine();
        System.out.println("nhap don gia: ");
        dongia = sc.nextDouble();
        System.out.println("nhap giam gia: ");
        giamgia = sc.nextDouble();
    }
    public static void main(String[] args) {
        sanpham n1 = new sanpham();
        n1.nhap();
        n1.xuat();
    }
}
