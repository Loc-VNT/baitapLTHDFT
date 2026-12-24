package baitapP1.bai8;

public class sanpham {
  public String tenSp;
    public double donGia;
    public double giamGia;

    public sanpham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public sanpham(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    private double getThueNhapKhau() {
        return donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        sanpham sp1 = new sanpham("Laptop", 30000000, 3000000);
        sanpham sp2 = new sanpham("Chuot", 900000);

        sp1.xuat();
        System.out.println("-----------------");
        sp2.xuat();
    }
}
