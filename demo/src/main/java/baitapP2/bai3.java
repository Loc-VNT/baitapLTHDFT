package baitapP2;

import java.util.ArrayList;
import java.util.Scanner;

public class bai3 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> ds = new ArrayList<>();

        System.out.print("Nhap so luong sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten sinh vien thu " + (i + 1) + ": ");
            String ten = sc.nextLine();
            ds.add(ten);
        }

        System.out.println("Danh sach sinh vien:");
        for (int i = 0; i < ds.size(); i++) {
            System.out.println((i + 1) + ". " + ds.get(i));
        }

        System.out.println("Tong so sinh vien: " + ds.size());

}
}