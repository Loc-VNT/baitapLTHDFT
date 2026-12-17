package chuong2;

public class Sinhvien {
    //B1: Khai bao thuoc tinh
    private  String hoTen;
    private double Diem;
    //B2: Tao ham Tao
    public Sinhvien(){//Ham tao ko tham so
        hoTen ="";
        Diem =0;
    }
    //Ham tạo có tham số
    public Sinhvien(String hoTen, double diem) {
        this.hoTen = hoTen;
        Diem = diem;
    }
    //B3: Tạo getter setter
    public String getHoTen() {
        return hoTen;
    }
    public double getDiem() {
        return Diem;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public void setDiem(double diem) {
        if(diem < 0 || diem >10){
            System.out.println("Diem nhap ko hop le tu 0 den 10");
        }
        else{
            Diem = diem;
        }
    }
    public static void main(String[] args) {
        //Tạo đối tượng
        Sinhvien e1 = new Sinhvien();
        e1.setDiem(8);
        System.out.println(e1.getDiem());
    }
}

