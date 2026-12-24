package baitapP2;

import java.util.ArrayList;
import java.util.Scanner;

public class bai1 {
    
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
    ArrayList<Integer> ds = new ArrayList<>();

    System.out.print("Nhap n: ");
    int n = sc.nextInt();

    for (int i = 0; i < n; i++) {
        System.out.print("Nhap so nguyen: ");
        ds.add(sc.nextInt());
    }

    System.out.println("danh sach vua nhap:");
    for (int x : ds) {
        System.out.print(x + " ");
    }
    System.out.println();

    System.out.println("So luong phan tu: " + ds.size());
}
}
