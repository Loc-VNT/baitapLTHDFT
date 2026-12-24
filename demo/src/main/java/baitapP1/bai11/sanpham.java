package baitapP1.bai11;

import java.util.Scanner;

public class sanpham {
    private String maSP;
    private String tenSP;
    private double dongia;
    private int SLTK;

    public sanpham(String maSP, String tenSP, double dongia, int SLTK) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.dongia = dongia;
        this.SLTK = SLTK;
    }

    public String getMaSP() {
        return maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public double getDongia() {
        return dongia;
    }

    public int getSLTK() {
        return SLTK;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public void setDongia(double dongia) {
        if (0 < dongia) {
            this.dongia = dongia;
        } else {
            System.out.println("don gia ko hop le");
        }
    }

    public void setSLTK(int SLTK) {
        if (SLTK >= 0) {
            this.SLTK = SLTK;
        } else {
            System.out.println("so luong ko hop le");
        }
    }

    public double TongGTTK() {
        return dongia * SLTK;
    }

    public void banhang(int SLbanhang) {
        if (SLbanhang <= SLTK) {
            SLTK = SLTK - SLbanhang;
            System.out.println("ban hang thanh cong");
        } else {
            System.out.println("ban hang ko thanh cong");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ma san pham: ");
        String ma = sc.nextLine();

        System.out.print("Nhap ten san pham: ");
        String ten = sc.nextLine();

        System.out.print("Nhap don gia: ");
        double gia = sc.nextDouble();

        System.out.print("Nhap so luong ton kho: ");
        int soLuong = sc.nextInt();

        sanpham sp = new sanpham(ma, ten, gia, soLuong);
        System.out.println("Tong gia tri ton kho: " + sp.TongGTTK());

        System.out.print("Nhap so luong can ban: ");
        int soLuongBan = sc.nextInt();
        sp.banhang(soLuongBan);
        System.out.println("Con lai: " + sp.getSLTK());

    }
}
