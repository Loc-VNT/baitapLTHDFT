package baitapP1.bai12_13;

import java.util.Scanner;

public class nhanvien {
    private String maNV;
    private String hoten;
    private double luongCB;
    private int ngaycong;

    public nhanvien(String maNV, String hoten, double luongCB, int ngaycong) {
        this.maNV = maNV;
        this.hoten = hoten;
        setngaycong(ngaycong);
        setluongCB(luongCB);
    }

    public String getMaNV() {
        return maNV;
    }

    public String getHoten() {
        return hoten;
    }

    public double getLuongCB() {
        return luongCB;
    }

    public int getNgaycong() {
        return ngaycong;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public void setluongCB(double luongCB) {
        if (luongCB > 0) {
            this.luongCB = luongCB;
        } else {
            System.out.println("gia tri ko hop le");
        }
    }

    public void setngaycong(int ngaycong) {
        if (ngaycong >= 0 || ngaycong <= 31) {
            this.ngaycong = ngaycong;
        } else {
            System.out.println("so ngay ko hop le");
        }
    }

    public double luongthuclinh() {
        return luongCB * ngaycong / 26;
    }

    public void hienThi() {
        System.out.println("ma nhan vien:" + maNV);
        System.out.println("ho va ten:" + hoten);
        System.out.println("so ngay cong:" + ngaycong);
        System.out.println("luong co ban:" + luongCB);
        System.out.println("luong linh thuc:" + luongthuclinh());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ma nhan vien: ");
        String ma = sc.nextLine();
        System.out.print("Nhap ho ten: ");
        String ten = sc.nextLine();
        System.out.print("Nhap luong co ban: ");
        double luong = sc.nextDouble();
        System.out.print("Nhap so ngay cong: ");
        int ngay = sc.nextInt();
        nhanvien n1 = new nhanvien(ma, ten, luong, ngay);
        n1.hienThi();
    }
}
