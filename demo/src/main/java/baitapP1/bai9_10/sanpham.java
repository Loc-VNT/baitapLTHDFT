package baitapP1.bai9_10;

import java.util.Scanner;

public class sanpham {
private String tenSP;
private double dongia;
private double giamgia;
 private double thueNhapKhau() {
        return dongia * 0.1;
    }
    public sanpham(String tenSP,double dongia,double giamgia){
        this.tenSP = tenSP;
        this.dongia = dongia;
        this.giamgia = giamgia;
    }
public sanpham(String tenSP,double dongia){
    this(tenSP, dongia,0);
}
     public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }
    public void setDongia(double dongia) {
        this.dongia = dongia;
    }
    public void setGiamgia(double giamgia) {
        this.giamgia = giamgia;
    }
     public String getTenSP() {
        return tenSP;
    }
    public double getDongia() {
        return dongia;
    }
    public double getGiamgia() {
        return giamgia;
    }
     public void xuat(){
        System.out.println("ten san pham: " + tenSP);
        System.out.println("don gia: " + dongia);
        System.out.println("giam gia: " + giamgia);
        System.out.println("thue nhap khau: " + thueNhapKhau());
    }
    public void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap ten san pham: ");
        tenSP = sc.nextLine();
        System.out.println("nhap don gia: ");
        dongia = sc.nextDouble();
        System.out.println("nhap giam gia: ");
        giamgia = sc.nextDouble();
    }
    public static void main(String[] args) {
        sanpham n1 = new sanpham("laptop",30000000,3000000);
        sanpham n2 = new sanpham("chuot", 900000);
        n1.xuat();
        n2.xuat();

        
    }
}
