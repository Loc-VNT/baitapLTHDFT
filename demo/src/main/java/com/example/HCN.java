package baitap;

import java.util.Scanner;

public class HCN {
double dai;
double rong;
public HCN(){//khong tham so
    dai = 0;
    rong = 0;
}
public HCN(double dai, double rong){//contructor co tham so
this.dai = dai;
this.rong = rong;
}
void nhapHCN(){
    Scanner sc = new Scanner(System.in);
System.out.println("nhap chieu dai: ");
    dai = sc.nextDouble();
System.out.println("nhap chieu rong: ");
    rong = sc.nextDouble();
}
double dientich(){
    return dai * rong;
}
void Square(){
    if (dai == rong) {
        System.out.println("ban vua nhap hinh vuong");
    }else{
        System.out.println("ban vua nhap hinh chu nhat");
    }
}
public static void main(String[] args) {
    HCN N1 = new HCN(5,5);
    System.out.println("dien tich HCN: " + N1.dientich());
    N1.Square();
    HCN N2 = new HCN();
    N2.nhapHCN();
    N2.Square();
}
}
