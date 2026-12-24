package baitapP1.bai7;

import java.util.Scanner;

public class SP {
private String tenSP;
private String maSP;
private double donGia;
private int SL;

public void nhap(){
    Scanner crl = new Scanner(System.in);
    System.out.println("nhap ten san pham: ");
    tenSP = crl.nextLine();
     System.out.println("nhap ma san pham: ");
    maSP = crl.nextLine();
     System.out.println("nhap don gia: ");
    donGia = crl.nextDouble();
     System.out.println("nhap so luong: ");
    SL = crl.nextInt();
    }

    public void xuat(){
        System.out.println("ten san pham: " + tenSP);
         System.out.println("ma san pham: " + maSP);
          System.out.println("don gia: " + donGia);
           System.out.println("so luong san pham: " + SL);
    }
    public static void main(String[] args) {
        SP sp1 = new SP();
        SP sp2 = new SP();

        System.out.println("--- nhap san pham 1---");
        sp1.nhap();
        System.out.println("---nhap san pham 2---");
        sp2.nhap();

        sp2.xuat(); 
        sp1.xuat();
    }
}
