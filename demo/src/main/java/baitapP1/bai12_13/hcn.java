package baitapP1.bai12_13;

import java.util.Scanner;

public class hcn {
    private double chieudai = 1.0; 
    private double chieurong = 1.0;
public hcn(){
}
    public hcn(double chieudai,double chieurong){
        setchieudai(chieudai);
        setchieurong(chieurong);
    }
        public void setchieudai(double chieudai) {
            if (chieudai > 0) { 
                this.chieudai = chieudai;
            }else{
                System.out.println("khong duoc be hon 0");
            }
   
}
public void setchieurong(double chieurong) {
    if (chieurong > 0) {
         this.chieurong = chieurong;
}else{
    System.out.println("gia tri ko hop le");
}
    }
   
public double getchieudai() {
    return chieudai;
}
public double getchieurong() {
    return chieurong;
}
    
public double tinhChuVi() {
        return (chieudai + chieurong) * 2;
    }

    public double tinhDienTich() {
        return chieudai * chieurong;
    }

    public boolean kiemTraHinhVuong() {
        return chieudai == chieurong;
    }
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        double dai = sc.nextDouble();
        System.out.print("Nhap chieu rong: ");
        double rong = sc.nextDouble();

        hcn h = new hcn(dai, rong);
        System.out.println("Chu vi: " + h.tinhChuVi());
        System.out.println("Dien tich: " + h.tinhDienTich());
        if (h.kiemTraHinhVuong()) {
            System.out.println("La hinh vuong");
        } else {
            System.out.println("Khong phai hinh vuong");
        }

}
}
