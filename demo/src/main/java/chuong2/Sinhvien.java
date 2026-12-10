package chuong2;

public class Sinhvien {
    //khai bao thuoc tinh
int maSV;
String hoTen;
public Sinhvien(){
    hoTen = "anh hoang";
    maSV = 1;
}
//khai bao ham khoi tao contructor
public Sinhvien(int p1,String p2){ //contructor co tham so
    maSV = p1;
    hoTen = p2;
}
//phuong thuc hien thi 
    void hienthi(){
        System.out.println("ma sinh vien: " +maSV);
        System.out.println("ho va ten: " + hoTen);
    }
    public static void main(String[] args) {
        Sinhvien n1 = new Sinhvien();
        n1.hienthi();
        Sinhvien n2 = new Sinhvien(501260150,"Vo Nguyen Tan Loc");//tao doi tuong 
        n2.hienthi();
    }
}
