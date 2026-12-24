package baitapP1.bai9_10;

public class sinhvien {
    private String maSV;
    private String tenSV;
    private int tuoi;
    private double diemTB;
    public sinhvien(){
        tenSV = "nguyen van muoi";
        maSV = "1234567";
        tuoi = 20;
        diemTB = 5.0;
    }
    public sinhvien(String tenSV,String maSV,int tuoi,double diemTB){
            this.tenSV = tenSV;
            this.maSV = maSV;
            setTuoi(tuoi);
            setDiemTB(diemTB);
    }
    public String getMaSV() {
        return maSV;
    }
    public String getTenSV() {
        return tenSV;
    }
    public int getTuoi() {
        return tuoi;
    }
    public double getDiemTB() {
        return diemTB;
    }
    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }
    public void setTenSV(String tenSV) {
        this.tenSV = tenSV;
    }
    public void setTuoi(int tuoi) {
        if (tuoi < 18 || tuoi > 100) {
            System.out.println("so tuoi khong hop le");
        }else{
            this.tuoi= tuoi;
        }
    }
    public void setDiemTB(double diemTB) {
         if(diemTB < 0 || diemTB >10){
            System.out.println("Diem nhap ko hop le tu 0 den 10");
        }
        else{
            this.diemTB = diemTB;
        }
    }
    public String xepLoaiHocLuc() {
        if (diemTB >= 8.0) return "Gioi";
        else if (diemTB >= 6.5) return "Kha";
        else if (diemTB >= 5.0) return "Trung binh";
        else return "Yeu";
    }
    public void hienThiThongTin() {
        System.out.println("Ma SV: " + maSV);
        System.out.println("Ho ten: " + tenSV);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem TB: " + diemTB);
        System.out.println("Hoc luc: " + xepLoaiHocLuc());
    }
    public static void main(String[] args) {
     sinhvien n1 = new sinhvien();
     n1.hienThiThongTin();
     sinhvien n2 = new sinhvien("nguyen van chin","764656337",21,7.5);
     n2.hienThiThongTin();   
    } 
}
