package baitapP2;

import java.util.ArrayList;
import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    ArrayList<Double> ds = new ArrayList<>();

    System.out.print("nhap n: ");
    int n = sc.nextInt();

    for (int i = 0; i < n; i++) {
        System.out.print("Nhap so nguyen: ");
        ds.add(sc.nextDouble());
    }

    System.out.println("danh sach vua nhap:");
    for (double s : ds) {
        System.out.print(s + " ");
    }
    System.out.println();
    double tong = 0;
    for(double x : ds){
        tong+= x;
    }
    System.out.println("tong = " + tong);
    
    if(ds.size() > 0){
        double diemTB = tong/ ds.size();
        System.out.println("trung binh cong: " + diemTB);
    }else{
        System.out.println("ko tinh duoc");
    }
    }
  
}
